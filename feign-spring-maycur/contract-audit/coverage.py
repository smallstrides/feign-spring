"""Check explicit reviewed field bindings independently against Java sources and test results."""
import argparse,hashlib,json,re,xml.etree.ElementTree as ET
from pathlib import Path
from audit import code_inventory


def verify(directory,repo):
    load=lambda name:json.loads((directory/'catalog'/name).read_text())
    reviews=json.loads((directory/'contract-reviews.json').read_text());fields=load('fields.json');examples=load('examples.json');operations=load('operations.json');manifest=json.loads((directory/'snapshot-manifest.json').read_text());source_hashes={p['url']:p.get('sha256') for p in manifest['pages']};results=[]
    java_ops=code_inventory(repo)
    reviewed_examples=directory/'reviewed-example-shapes.json'
    if reviewed_examples.exists():
        original={e['id']:e for e in examples}
        for example in json.loads(reviewed_examples.read_text()):
            assert example['id'] in original and original[example['id']]['status']=='not_strict_json','Only non-strict source examples can have reviewed shapes'
            assert source_hashes[example['page']]==example['source_sha256'],'Reviewed example source version changed'
            assert example.get('review_note'),'Manual example normalization needs a review note'
            examples=[e for e in examples if e['id']!=example['id']]+[example]
    def java_fields(fqcn):
        source=repo/'feign-spring-maycur/src/main/java'/Path(fqcn.replace('.','/')+'.java')
        text=source.read_text();found={name:typ.strip() for typ,name in re.findall(r'private\s+(?:final\s+)?([\w<>, .?]+?)\s+(\w+)\s*(?:=|;)',text)}
        return found,hashlib.sha256(source.read_bytes()).hexdigest()
    for review in reviews:
        sources=[{'url':review['source_url'],'sha256':review['source_sha256']}]+review.get('additional_sources',[])
        for source in sources:
            assert source_hashes[source['url']]==source['sha256'],'Reviewed source version changed'
        urls={source['url'] for source in sources}
        observed={f['id'] for f in fields if f['page'] in urls}
        excluded=review.get('excluded_field_rows',{})
        assert not (set(excluded)&set(review['field_bindings'])),'A source row cannot be both bound and excluded'
        assert all(reason.strip() for reason in excluded.values()),'Excluded fields need a scope reason'
        assert observed==set(review['field_bindings'])|set(excluded),'Unbound or invented source field rows' 
        code_hashes={}
        example_entries=[e for e in examples if e['page'] in urls and e['status']=='parsed']
        excluded_examples=review.get('excluded_examples',{})
        assert all(reason.strip() for reason in excluded_examples.values()),'Excluded examples need a scope reason'
        assert set(excluded_examples)<={e.get('id') for e in example_entries},'Invented example exclusion'
        example_entries=[e for e in example_entries if e.get('id') not in excluded_examples]
        source_example_paths={path for e in example_entries for path in e['shape'] if path}
        if 'example_bindings_by_id' in review:
            bindings=review['example_bindings_by_id']
            assert {e['id'] for e in example_entries}==set(bindings),'Unbound source example'
            for example in example_entries:
                assert {path for path in example['shape'] if path}==set(bindings[example['id']]),'Unbound example-only response field'
            example_bindings=[item for mapping in bindings.values() for item in mapping.items()]
        else:
            assert source_example_paths==set(review['example_bindings']),'Unbound example-only response field'
            example_bindings=list(review['example_bindings'].items())
        field_bindings=[(source,bind) for source,value in review['field_bindings'].items() for bind in (value if isinstance(value,list) else [value])]
        assert all(not isinstance(value,list) or value for value in review['field_bindings'].values()),'Empty field binding expansion'
        for source,bind in field_bindings+example_bindings:
            fqcn,property_name=bind.rsplit('#',1)
            if '(' in property_name:
                match=re.fullmatch(r'(\w+)\((\w+)\)',property_name)
                assert match,'Invalid request-root binding'
                source=repo/'feign-spring-maycur/src/main/java'/Path(fqcn.replace('.','/')+'.java')
                method=re.search(r'\b'+re.escape(match[1])+r'\s*\(([\s\S]*?)\)\s*;',source.read_text())
                assert method and ('@RequestBody' in method[1] or '@PathVariable' in method[1]) and re.search(r'\b'+re.escape(match[2])+r'\b',method[1]),'Request-root parameter missing'
                digest=hashlib.sha256(source.read_bytes()).hexdigest()
            else:
                properties,digest=java_fields(fqcn);assert property_name in properties,bind
                assert properties[property_name] not in ['Object','Map<String, Object>'],'Unapproved generic fallback'
            code_hashes[fqcn]=digest
        assert any(c['class']==review['api'] and c['method']==review['method'] and c['path']==review['path'] for c in java_ops),'Java route differs from reviewed route'
        test_file=repo/'feign-spring-maycur/build/test-results/test'/('TEST-'+review['test_suite']+'.xml')
        source_files=list((repo/'feign-spring-maycur/src').rglob('*.java'))
        assert not source_files or test_file.stat().st_mtime >= max(p.stat().st_mtime for p in source_files),'Protocol test results are older than Java source changes'
        suite=ET.parse(test_file).getroot();passed={t.attrib['name'] for t in suite.findall('testcase') if t.find('failure') is None and t.find('error') is None and t.find('skipped') is None}
        assert set(review['tests'])<=passed,'Required protocol tests have not passed'
        for op in operations:
            if any(s['page']==review['source_url'] for s in op['sources']) and op['method']==review['method'] and op['path']==review['path']:
                op['status']='verified_local_contract';op['contract_review']='reviewed_source_fields_and_protocol_tests';op['code_candidates']=[c for c in java_ops if c['class']==review['api']]
        results.append({'api':review['api'],'source':review['source_url'],'status':'verified_local_contract','source_field_rows_bound':len(review['field_bindings']),'source_field_rows_outside_operation':len(excluded),'example_paths_bound':len(source_example_paths),'tests':review['tests'],'code_sha256':code_hashes,'live_verification':'not_run'})
    summary=load('summary.json');summary['code_operations']=len(java_ops);summary['contract_verified_operations']=len(results)
    for name,value in [('coverage.json',results),('operations.json',operations),('code-mappings.json',java_ops),('summary.json',summary)]:
        (directory/'catalog'/name).write_text(json.dumps(value,ensure_ascii=False,indent=2)+'\n')
    print('Explicit contract coverage verified:',len(results),'operation(s); current Java operations:',len(java_ops))

if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('--directory',type=Path,default=Path(__file__).resolve().parent);p.add_argument('--repo',type=Path,default=Path('.'));a=p.parse_args();verify(a.directory,a.repo)
