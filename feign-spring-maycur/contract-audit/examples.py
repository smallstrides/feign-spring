"""Keep example key/type evidence without copying credentials or business sample values."""
import argparse,collections,gzip,json
from pathlib import Path
from audit import article_html,blocks


def shape(value,prefix='',out=None):
    if out is None:out={}
    kind='object' if isinstance(value,dict) else 'array' if isinstance(value,list) else 'null' if value is None else 'boolean' if isinstance(value,bool) else 'number' if isinstance(value,(int,float)) else 'string'
    out.setdefault(prefix,set()).add(kind)
    if isinstance(value,dict):
        for name,child in value.items():shape(child,prefix+('.' if prefix else '')+name,out)
    elif isinstance(value,list):
        for child in value:shape(child,prefix+'[]',out)
    return {key:sorted(kinds) for key,kinds in out.items()} if prefix=='' else out


def build(snapshot,directory):
    manifest=json.loads((snapshot/'crawl.json').read_text());examples=[];issues=[]
    fields=json.loads((directory/'fields.json').read_text());page_fields=collections.defaultdict(list)
    for f in fields:page_fields[f['page']].append(f)
    for record in manifest['pages']:
        if record['status']!=200:continue
        article,_=article_html(gzip.decompress((snapshot/record['file']).read_bytes()))
        if article is None:continue
        n=0
        for block in blocks(article):
            if block['kind']!='pre':continue
            text=block['text'].strip()
            if not text.startswith(('{','[')):continue
            n+=1;example={'id':record['url']+'#example-'+str(n),'page':record['url'],'role':block['role'],'heading_path':block['headings']}
            try:parsed=json.loads(text)
            except json.JSONDecodeError as error:
                example['status']='not_strict_json';example['parse_error']={'line':error.lineno,'column':error.colno,'reason':error.msg};examples.append(example);continue
            example.update({'status':'parsed','shape':shape(parsed),'top_level_keys':sorted(parsed) if isinstance(parsed,dict) else None})
            examples.append(example)
            if example['role']=='request' and isinstance(parsed,dict):
                tables=collections.OrderedDict()
                for f in page_fields[record['url']]:
                    if f['role']=='request':tables.setdefault(f['table'],[]).append(f)
                if tables:
                    root=next(iter(tables.values()))
                    if len(root)==1 and root[0]['name']=='request' and 'request' not in parsed:
                        issues.append({'kind':'request_wrapper_vs_flat_example','page':record['url'],'field':root[0]['id'],'example':example['id'],'sample_keys':sorted(parsed)})
    for name,data in [('examples.json',examples),('example-issues.json',issues)]:
        (directory/name).write_text(json.dumps(data,ensure_ascii=False,indent=2)+'\n')
    print('Examples:',len(examples),'strict JSON:',sum(x['status']=='parsed' for x in examples),'wrapper discrepancies:',len(issues))

if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('--snapshot',type=Path,required=True);p.add_argument('--catalog',type=Path,required=True);a=p.parse_args();build(a.snapshot,a.catalog)
