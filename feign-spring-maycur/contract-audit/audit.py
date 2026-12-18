#!/usr/bin/env python3
"""Build a conservative Maycur contract census from a hashed public-document snapshot."""
import argparse, collections, gzip, hashlib, json, re
from pathlib import Path
from urllib.parse import urljoin, urlsplit
from bs4 import BeautifulSoup
import markdown

METHODS = r'GET|POST|PUT|PATCH|DELETE|HEAD|OPTIONS'
PATH = re.compile(r'(?<![A-Za-z0-9_])(?:https?://[A-Za-z0-9.:-]+)?(?:/?api/|/?openapi/)[A-Za-z0-9_~.%:{}/*-]+(?:\?[^\s`"<>，。；]+)?')
HEADINGS = re.compile(r'^h[1-6]$')
ADDRESS = re.compile(r'接口地址|请求地址|请求URL|请求url|接口URL|接口url|接口路径|请求路径|API地址|URL地址|接口信息')
NAME_HEADERS = ['变量名','变量名称','英文名','字段英文名','参数英文名','字段名称','字段名','参数名称','参数名','参数key','参数Key','参数KEY','字段','名称','参数','字段code','字段编码','参数编码','参数key值']
TYPE_HEADERS = ['字段类型','参数类型','类型']
REQUIRED_HEADERS = ['是否必填','是否必须','是否必需','必填','必需','必填性','必有']
DETAIL_HEADERS = ['字段说明','参数说明','说明','描述','备注','字段描述','参数描述']


def dump(path, value):
    path.write_text(json.dumps(value, ensure_ascii=False, indent=2) + '\n')


def article_html(raw):
    """Render source Markdown separately; never treat sidebar HTML as article evidence."""
    text = raw.decode('utf-8-sig', errors='replace')
    if text.lstrip().startswith(('# ', '## ', '---\n')):
        return BeautifulSoup(markdown.markdown(text, extensions=['tables','fenced_code']), 'lxml'), 'markdown'
    soup = BeautifulSoup(raw, 'lxml')
    return soup.select_one('.markdown-section'), 'html'


def blocks(article):
    """Preserve document order and heading context without duplicate nested block text."""
    result=[]; headings={}; role='unspecified'; address=False
    for node in article.find_all(['h1','h2','h3','h4','h5','h6','pre','p','table','li']):
        if node.find_parent(['pre','table']): continue
        text=node.get_text('\n' if node.name=='pre' else ' ', strip=True)
        if HEADINGS.match(node.name):
            level=int(node.name[1]);headings={k:v for k,v in headings.items() if k<level};headings[level]=text
            if re.search(r'响应|返回|回传参数',text): role='response'
            elif re.search(r'请求参数|入参|输入参数|请求体|接收参数',text): role='request'
            elif re.search(r'请求头|Header|header',text): role='request_headers'
            address=bool(ADDRESS.search(text))
        result.append({'node':node,'text':text,'kind':node.name,'headings':list(headings.values()),'role':role,'address_context':address})
    return result


def index_for(headers, choices):
    for wanted in choices:
        for i,h in enumerate(headers):
            if h.replace(' ','').strip()==wanted: return i
    return None


def table_grid(table):
    """Expand row/column spans so a parent field is not lost on its later child rows."""
    grid=[];spans={}
    for row_index,tr in enumerate(table.find_all('tr')):
        if tr.find_parent('table') != table: continue
        row=[];column=0
        for cell in tr.find_all(['td','th'],recursive=False):
            while (row_index,column) in spans:
                row.append(spans[(row_index,column)]);column+=1
            text=cell.get_text(' ',strip=True)
            item={'text':text,'links':[{'label':a.get_text(' ',strip=True),'href':a['href']} for a in cell.select('a[href]')]}
            width=int(cell.get('colspan',1));height=int(cell.get('rowspan',1))
            for offset in range(width):
                row.append(item)
                for future in range(1,height):spans[(row_index+future,column+offset)]=item
            column+=width
        while (row_index,column) in spans:
            row.append(spans[(row_index,column)]);column+=1
        grid.append(row)
    return grid


def parse_fields(page, ordered):
    """Retain row-level source evidence; unresolved nested paths are never silently flattened."""
    fields=[];tables=[];issues=[]
    for block_index,block in enumerate(ordered):
        if block['kind']!='table':continue
        rows=table_grid(block['node']);table_id=page+'#table-'+str(len(tables)+1)
        if not rows:continue
        headers=[x['text'] for x in rows[0]];name_col=index_for(headers,NAME_HEADERS)
        table={'id':table_id,'page':page,'heading_path':block['headings'],'role':block['role'],'headers':headers,'rows':[[cell['text'] for cell in row] for row in rows[1:]],'row_count':max(0,len(rows)-1),'kind':'field_table' if name_col is not None else 'unclassified_table'}
        tables.append(table)
        if name_col is None:
            issues.append({'kind':'unclassified_table','page':page,'source':table_id,'headers':headers});continue
        type_col=index_for(headers,TYPE_HEADERS);required_col=index_for(headers,REQUIRED_HEADERS);detail_col=index_for(headers,DETAIL_HEADERS)
        child_col=index_for(headers,['子字段名称','子字段名','子参数名称'])
        for n,row in enumerate(rows[1:],1):
            def value(i):return row[i]['text'] if i is not None and i<len(row) else None
            name=value(name_col)
            if not name or name in ['---','—','字段名称']:continue
            child=value(child_col)
            field={'id':table_id+':row-'+str(n),'page':page,'table':table_id,'heading_path':block['headings'],'role':block['role'],'name':name,'child_name':child,'type':value(type_col),'required':value(required_col),'description':value(detail_col),'path':name+('.'+child if child else ''),'path_status':'table_relative_only','references':[]}
            for column,cell in enumerate(row):
                for link in cell['links']:
                    field['references'].append({'label':link['label'],'url':urljoin(page,link['href']),'column':column,'is_type_reference':column==type_col})
            fields.append(field)
            if type_col is None:field['type_status']='not_documented_in_table'
            if block['role']=='unspecified':field['role_status']='needs_review'
    return fields,tables,issues


def endpoint_mentions(ordered):
    mentions=[]
    for i,block in enumerate(ordered):
        matches=list(PATH.finditer(block['text']))
        if block['address_context'] or re.search(r'\b(?:'+METHODS+r')\s+/',block['text'],re.I):
            generic=re.compile(r'(?<![A-Za-z0-9_/])(?:https?://[A-Za-z0-9.:-]+)?/[A-Za-z0-9_{][A-Za-z0-9_~.%:{}/*-]*(?:\?[^\s`"<>，。；]+)?')
            spans={(m.start(),m.end()) for m in matches}
            for candidate in generic.finditer(block['text']):
                if not any(a<=candidate.start() and candidate.end()<=z for a,z in spans):matches.append(candidate)
        for match in matches:
            raw=match.group().rstrip('.,;:)]}，。；')
            # Preserve a trailing path-template brace rather than treating it as prose punctuation.
            if '{' in match.group().split('?')[0] and match.group().split('?')[0].endswith('}'):raw=match.group().split('?')[0]
            path=urlsplit(raw).path if raw.startswith('http') else raw.split('?',1)[0]
            if not path.startswith('/'):path='/'+path
            before=block['text'][max(0,match.start()-16):match.start()]
            inline=re.search(r'\b('+METHODS+r')\s*$',before,re.I)
            is_definition=block['address_context'] or bool(inline)
            methods=[inline.group(1).upper()] if inline else []
            if is_definition and not methods:
                # Prefer an adjacent method section; do not cross the next API address definition.
                for j in range(i+1,min(len(ordered),i+11)):
                    nxt=ordered[j]
                    if nxt['kind'].startswith('h') and ADDRESS.search(nxt['text']):break
                    if nxt['kind'] in ['pre','p'] and re.match(r'^\s*(?:'+METHODS+r')(?:\s|$)',nxt['text'],re.I):
                        methods=re.findall(r'\b('+METHODS+r')\b',nxt['text'].splitlines()[0],re.I);methods=[x.upper() for x in methods];break
                    if re.search(r'请求类型|请求方式|接口方式|请求方法|HTTP方法',nxt['text']) and re.search(r'\b('+METHODS+r')\b',nxt['text'],re.I):
                        methods=re.findall(r'\b('+METHODS+r')\b',nxt['text'],re.I);methods=[x.upper() for x in methods];break
                if not methods:
                    for k in range(i-1,-1,-1):
                        previous=ordered[k]
                        if previous['kind'] not in ['pre','p','li','table']:continue
                        labelled=re.search(r'(?:请求方式|接口方式|请求类型|请求方法|HTTP方法|HTTP Method|Method|方法)\s*[:：]?\s*('+METHODS+r')\b',previous['text'],re.I)
                        if labelled:methods=[labelled.group(1).upper()];break
                        if not re.match(r'^\s*(?:'+METHODS+r')(?:\s|$)',previous['text'],re.I):continue
                        context=' '.join(previous['headings'])
                        if re.search(r'请求方式|接口方式|请求类型|请求方法|HTTP方法',context):
                            methods=[x.upper() for x in re.findall(r'\b('+METHODS+r')\b',previous['text'].splitlines()[0],re.I)];break
            mentions.append({'path':path,'raw':raw,'methods':sorted(set(methods)),'block':i,'heading_path':block['headings'],'definition':is_definition,'kind':block['kind']})
    return mentions


def parse_page(record, raw):
    article,format_=article_html(raw)
    result={'url':record['url'],'status':record['status'],'sha256':record['sha256'],'source_format':format_,'title':record.get('title',''),'labels':record.get('labels',[]),'discovered_by':record.get('discovered_by',[])}
    if article is None:return result,[],[],[{'kind':'article_missing','page':record['url']}]
    h=article.find('h1');result['title']=h.get_text(' ',strip=True) if h else result['title']
    ordered=blocks(article);fields,tables,issues=parse_fields(record['url'],ordered);mentions=endpoint_mentions(ordered)
    body=article.get_text(' ',strip=True)
    hosts=sorted(set(re.findall(r'https?://(?:[A-Za-z0-9-]+\.)?maycur\.com(?::[0-9]+)?',body))-{'https://openapi-ng.maycur.com','https://www.maycur.com','http://www.maycur.com'})
    result.update({'field_count':len(fields),'table_count':len(tables),'endpoint_mentions':mentions,'service_host_hints':hosts,'tables':tables})
    # Every document is assigned a conservative initial category, never silently excluded.
    path=urlsplit(record['url']).path
    if mentions and any(m['definition'] for m in mentions):category='operation_document'
    elif fields:category='schema_or_callback_document'
    elif path.startswith('/integrated-external/'):category='external_integration_document'
    else:category='guide_or_unresolved_document'
    result['category']=category
    return result,fields,mentions,issues


def code_inventory(repo):
    """Read declarative mappings independently of document extraction."""
    found=[]
    base=repo/'feign-spring-maycur/src/main/java'
    for p in sorted(base.rglob('*.java')):
        text=p.read_text();package=re.search(r'package\s+([\w.]+)',text)
        if '@FeignClient' not in text or not package:continue
        for m in re.finditer(r'@(Get|Post|Put|Patch|Delete)Mapping\s*\((.*?)\)\s*([\w<>.? ,]+?)\s+(\w+)\s*\(',text,re.S):
            path=re.search(r'"([^"\n]+)"',m[2])
            if path:found.append({'method':m[1].upper(),'path':path[1],'class':package[1]+'.'+p.stem,'java_method':m[4],'source':str(p.relative_to(repo)),'status':'code_present_not_contract_verified'})
    return found


def build(snapshot, output, repo):
    manifest=json.loads((snapshot/'crawl.json').read_text());pages=[];fields=[];issues=[];definitions=[];raw_mentions=[]
    for record_number,record in enumerate(manifest['pages'],1):
        if record_number % 100 == 0:print('Parsed pages:',record_number,flush=True)
        if record['status']!=200:
            pages.append({'url':record['url'],'status':record['status'],'labels':record.get('labels',[]),'category':'fetch_failed'})
            issues.append({'kind':'fetch_failed','page':record['url'],'http_status':record['status']});continue
        raw=gzip.decompress((snapshot/record['file']).read_bytes())
        if hashlib.sha256(raw).hexdigest()!=record['sha256']:raise ValueError('Snapshot hash mismatch: '+record['url'])
        page,local_fields,mentions,local_issues=parse_page(record,raw);pages.append(page);fields.extend(local_fields);issues.extend(local_issues)
        for m in mentions:
            item=dict(m,page=record['url'],title=page.get('title'),host_hints=page.get('service_host_hints',[]))
            raw_mentions.append(item)
            if m['definition']:definitions.append(item)
        if mentions and not any(m['definition'] for m in mentions):issues.append({'kind':'endpoint_mentions_without_definition','page':record['url']})
    grouped={}
    for item in definitions:
        for method in item['methods'] or [None]:
            # Keep host and document scope separate; never merge account systems by path alone.
            source_scope='platform' if '/platform/' in urlsplit(item['page']).path else 'external' if '/integrated-external/' in item['page'] else 'enterprise_or_special_service'
            key=(method,item['path'],tuple(item['host_hints']),source_scope)
            if key not in grouped:grouped[key]={'id':'OP-'+hashlib.sha256(json.dumps(key).encode()).hexdigest()[:12],'method':method,'path':item['path'],'host_hints':item['host_hints'],'scope':source_scope,'sources':[],'status':'unimplemented','contract_review':'pending'}
            grouped[key]['sources'].append({'page':item['page'],'title':item['title'],'heading_path':item['heading_path'],'block':item['block'],'raw_address':item['raw']})
            if method is None:issues.append({'kind':'method_unresolved','page':item['page'],'path':item['path']})
    operations=sorted(grouped.values(),key=lambda x:(x['scope'],x['path'],x['method'] or '',x['id']))
    implemented=code_inventory(repo)
    for op in operations:
        hits=[c for c in implemented if c['method']==op['method'] and c['path']==op['path']]
        if hits:
            op['code_candidates']=hits
            op['status']='ambiguous_service_code_match' if op['host_hints'] else 'code_present_not_contract_verified'
    output.mkdir(parents=True,exist_ok=True)
    summary={'entry':manifest['entry'],'captured_at':manifest['captured_at'],'pages_discovered':len(pages),'pages_fetched':sum(x['status']==200 for x in pages),'fetch_failures':sum(x['status']!=200 for x in pages),'operation_candidates':len(operations),'method_resolved':sum(x['method'] is not None for x in operations),'field_rows':len(fields),'tables':sum(x.get('table_count',0) for x in pages),'issues_by_kind':dict(collections.Counter(x['kind'] for x in issues)),'code_operations':len(implemented),'contract_verified_operations':0,'catalog_status':'initial_machine_census_requires_review'}
    dump(output/'pages.json',pages);dump(output/'operations.json',operations);dump(output/'fields.json',fields);dump(output/'issues.json',issues);dump(output/'summary.json',summary);dump(output/'code-mappings.json',implemented)
    print(json.dumps(summary,ensure_ascii=False,indent=2))
    return summary

if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__);parser.add_argument('--snapshot',type=Path,required=True);parser.add_argument('--output',type=Path,required=True);parser.add_argument('--repo',type=Path,required=True);a=parser.parse_args();build(a.snapshot,a.output,a.repo)
