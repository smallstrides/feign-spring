"""Expose nested-schema coverage and ambiguity without inventing missing document structure."""
import collections,json,re
from pathlib import Path
from urllib.parse import urldefrag

PRIMITIVES={'String','string','Long','long','Integer','integer','int','Boolean','boolean','bool','Double','double','Float','float','BigDecimal','Decimal','decimal','Number','number','List','list','Array','array','Object','object','Json','JSON','json','Date','date','Map','Set','DateTime','DateTimeInput'}

def build(directory):
    pages=json.loads((directory/'pages.json').read_text());fields=json.loads((directory/'fields.json').read_text())
    table_fields=collections.defaultdict(list);tables={};page_tables=collections.defaultdict(list)
    for page in pages:
        for table in page.get('tables',[]):
            tables[table['id']]=table
            if table['kind']=='field_table':page_tables[page['url']].append(table['id'])
    for field in fields:table_fields[field['table']].append(field)
    edges=[];field_edges=collections.defaultdict(list);unresolved=[]
    for field in fields:
        typ=field.get('type') or ''
        tokens=[t for t in re.findall(r'[A-Za-z_$][A-Za-z0-9_$]*',typ) if t not in PRIMITIVES]
        candidates=set()
        # A referenced page is evidence; different pages with matching labels are not interchangeable.
        for ref in field['references']:
            if not ref.get('is_type_reference'):continue
            url=urldefrag(ref['url'])[0]
            target=page_tables.get(url,[])
            if target:
                exact=[t for t in target if any(re.search(r'(?<![A-Za-z0-9_])'+re.escape(x)+r'(?![A-Za-z0-9_])',' '.join(tables[t]['heading_path']),re.I) for x in tokens)]
                candidates.update(exact or target[:1])
            else:unresolved.append({'field':field['id'],'reason':'linked_type_unavailable','target':url})
        if not candidates and tokens:
            for target in page_tables[field['page']]:
                if target==field['table']:continue
                last=tables[target]['heading_path'][-1] if tables[target]['heading_path'] else ''
                if any(re.search(r'(?<![A-Za-z0-9_])'+re.escape(t)+r'(?![A-Za-z0-9_])',last,re.I) for t in tokens):candidates.add(target)
        dynamic='customObject' in field['name'] or any(t.lower()=='customobject' for t in tokens)
        if dynamic:
            unresolved.append({'field':field['id'],'reason':'documented_dynamic_shape','type':typ});continue
        if len(candidates)==1:
            edge={'field':field['id'],'from_table':field['table'],'to_table':next(iter(candidates)),'collection':bool(re.search(r'List|Array|\[\]',typ,re.I))}
            edges.append(edge);field_edges[field['id']].append(edge)
        elif len(candidates)>1:unresolved.append({'field':field['id'],'reason':'multiple_possible_type_tables','candidates':sorted(candidates),'type':typ})
        elif tokens:unresolved.append({'field':field['id'],'reason':'unresolved_named_type','type':typ})
        elif re.search(r'\b(?:Json|JSON|json|Object|object|Map)\b',typ):unresolved.append({'field':field['id'],'reason':'unexpanded_object_shape','type':typ})
    paths=[];roots=[]
    for page in pages:
        grouped=collections.defaultdict(list)
        for table in page.get('tables',[]):
            if table['kind']=='field_table' and table['role'] in ['request','response','request_headers']:grouped[table['role']].append(table['id'])
        for role,candidates in grouped.items():
            # These are root candidates. The document may use a type heading that is not a wire wrapper.
            root={'page':page['url'],'role':role,'table':candidates[0],'wire_shape_status':'requires_example_and_contract_review'};roots.append(root)
            def walk(table,prefix,visited):
                if len(paths)>250000:raise ValueError('Schema expansion exceeded explicit safety bound')
                if table in visited:return
                for field in table_fields[table]:
                    path=prefix+field['path']
                    paths.append({'root_page':page['url'],'role':role,'path':path,'field':field['id'],'source_page':field['page'],'type':field.get('type'),'required':field.get('required'),'verification':'candidate_not_wire_verified'})
                    for edge in field_edges[field['id']]:walk(edge['to_table'],path+('[]' if edge['collection'] else '')+'.',visited|{table})
            walk(root['table'],'',set())
    for name,value in [('schema-graph.json',{'roots':roots,'edges':edges,'unresolved':unresolved}),('field-paths.json',paths)]:
        (directory/name).write_text(json.dumps(value,ensure_ascii=False,indent=2)+'\n')
    print('Schema edges:',len(edges),'candidate paths:',len(paths),'unresolved shapes:',dict(collections.Counter(x['reason'] for x in unresolved)))

if __name__=='__main__':
    import argparse
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('directory',type=Path);build(p.parse_args().directory)
