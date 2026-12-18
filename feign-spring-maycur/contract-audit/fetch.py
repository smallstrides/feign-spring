import concurrent.futures as cf,gzip,hashlib,json,re,time,threading,argparse
from pathlib import Path
from urllib.parse import urljoin,urlsplit,urlunsplit,unquote
import requests
import markdown
from bs4 import BeautifulSoup
ROOT='https://openapi-ng.maycur.com/'
parser=argparse.ArgumentParser(description='Capture the public Maycur documentation closure; never calls business APIs.')
parser.add_argument('--output',type=Path,default=Path(__file__).resolve().parents[2]/'build/maycur-contract-audit')
OUT=parser.parse_args().output
OUT.mkdir(parents=True,exist_ok=True);(OUT/'raw').mkdir(exist_ok=True)
lock=threading.Lock();next_at=0

def get(url):
 global next_at
 with lock:
  pause=max(0,next_at-time.monotonic());next_at=max(next_at,time.monotonic())+.12
 time.sleep(pause)
 for attempt in range(3):
  try:
   r=requests.get(url,timeout=35,allow_redirects=True)
   return r,None
  except requests.RequestException as e:
   if attempt==2:return None,type(e).__name__
   time.sleep(1+attempt)

def canonical(url,base=ROOT):
 u=urlsplit(urljoin(base,url))
 if u.scheme not in ['http','https'] or u.hostname!='openapi-ng.maycur.com':return None
 path=unquote(u.path)
 if path=='/index.html':path='/'
 if path!='/' and not path.lower().endswith(('.html','.md')):return None
 if any(p=='..' for p in path.split('/')):return None
 return urlunsplit(('https',u.netloc,path,'',''))

seen={};queue={ROOT};sources={ROOT:{'entry'}};labels={};all_edges=set();probes=[]
for resource in ['search_index.json','sitemap.xml','robots.txt','SUMMARY.md']:
 r,error=get(urljoin(ROOT,resource));info={'url':urljoin(ROOT,resource),'status':r.status_code if r is not None else None,'error':error};probes.append(info)
 if r is None or r.status_code!=200:continue
 (OUT/('discovery-'+resource.replace('.','_')+'.gz')).write_bytes(gzip.compress(r.content))
 if resource.endswith('.json'):
  try:
   text=r.content.decode('utf-8-sig')
   stores=list(re.finditer(r'"store"\s*:', text));store=stores[-1] if stores else None
   # The Lunr search trie can exceed Python's JSON recursion limit; only its document store is needed.
   obj=json.JSONDecoder().raw_decode(text, store.end())[0] if store else json.loads(text)
   def visit(v):
    if isinstance(v,dict):
     for key,value in v.items():
      u=canonical(key)
      if u:queue.add(u);sources.setdefault(u,set()).add('search_index')
      if key.lower() in ['url','path','ref'] and isinstance(value,str):
       u=canonical(value)
       if u:queue.add(u);sources.setdefault(u,set()).add('search_index')
      visit(value)
    elif isinstance(v,list):
     for x in v:visit(x)
   visit(obj)
  except ValueError:info['parse_error']='not_json'
 elif resource.endswith('.xml'):
  soup=BeautifulSoup(r.content,'xml')
  for item in soup.select('loc'):
   u=canonical(item.get_text())
   if u:queue.add(u);sources.setdefault(u,set()).add('sitemap')
print('Discovery seeds:',len(queue),flush=True)

def fetch(url):
 r,error=get(url)
 record={'url':url,'status':r.status_code if r is not None else None,'error':error,'fetched_at':time.strftime('%Y-%m-%dT%H:%M:%SZ',time.gmtime())}
 links=[]
 if r is not None and r.status_code==200:
  record['final_url']=r.url;record['content_type']=r.headers.get('content-type','');record['sha256']=hashlib.sha256(r.content).hexdigest();key=hashlib.sha256(url.encode()).hexdigest()[:20];record['file']='raw/'+key+'.gz';record['bytes']=len(r.content)
  (OUT/record['file']).write_bytes(gzip.compress(r.content))
  is_markdown=r.content.lstrip().startswith(b'#')
  soup=BeautifulSoup(markdown.markdown(r.content.decode('utf-8-sig'),extensions=['tables','fenced_code']) if is_markdown else r.content,'lxml');section=soup.body if is_markdown else soup.select_one('.markdown-section');record['has_article']=section is not None;record['source_format']='markdown' if is_markdown else 'html'
  record['title']=(section.find('h1').get_text(' ',strip=True) if section and section.find('h1') else soup.title.get_text(' ',strip=True) if soup.title else '')
  for a in soup.select('a[href]'):
   target=canonical(a['href'],url)
   if not target:continue
   origin='sidebar' if a.find_parent(class_='book-summary') else 'article' if section and section in a.parents else 'other_link'
   links.append((target,origin,a.get_text(' ',strip=True)))
 return record,links
while queue:
 batch=sorted(queue-set(seen));queue=set()
 if not batch:break
 print('Fetching wave:',len(batch),'already:',len(seen),flush=True)
 with cf.ThreadPoolExecutor(max_workers=4) as ex:
  for record,links in ex.map(fetch,batch):
   u=record['url'];seen[u]=record
   for v,origin,label in links:
    sources.setdefault(v,set()).add(origin);
    if origin != 'sidebar' or u == ROOT:all_edges.add((u,v,origin));
    if label:labels.setdefault(v,set()).add(label)
    if v not in seen:queue.add(v)
   if len(seen)%100==0:print('Fetched:',len(seen),flush=True)
 for record in seen.values():
  record['discovered_by']=sorted(sources.get(record['url'],set()));record['labels']=sorted(labels.get(record['url'],set()))
 manifest={'entry':ROOT,'captured_at':time.strftime('%Y-%m-%dT%H:%M:%SZ',time.gmtime()),'probes':probes,'pages':sorted(seen.values(),key=lambda x:x['url']),'edges':[{'from':a,'to':b,'source':c} for a,b,c in sorted(all_edges)]}
 (OUT/'crawl.json').write_text(json.dumps(manifest,ensure_ascii=False,indent=2))
print('Done:',len(seen),'successful:',sum(x['status']==200 for x in seen.values()),'failed:',sum(x['status']!=200 for x in seen.values()),'edges:',len(all_edges),flush=True)
