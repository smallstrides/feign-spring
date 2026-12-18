"""Verify inventory bookkeeping and reconcile an independent source extraction."""
import argparse,hashlib,gzip,json
from pathlib import Path


def build(directory,snapshot=None):
    catalog=directory/'catalog';manifest=json.loads((directory/'snapshot-manifest.json').read_text());pages=json.loads((catalog/'pages.json').read_text());operations=json.loads((catalog/'operations.json').read_text());fields=json.loads((catalog/'fields.json').read_text())
    sources={p['url']:p for p in manifest['pages']};catalog_pages={p['url'] for p in pages}
    assert set(sources)==catalog_pages,'Source pages missing from catalog'
    assert all(e['from'] in sources and e['to'] in sources for e in manifest['edges']),'Broken crawl closure accounting'
    if snapshot:
        for page in sources.values():
            if page['status']==200:
                raw=gzip.decompress((snapshot/page['file']).read_bytes());assert hashlib.sha256(raw).hexdigest()==page['sha256'],page['url']
    field_ids={f['id'] for f in fields};assert len(field_ids)==len(fields),'Duplicate field IDs'
    assert all(f['page'] in sources and f.get('path_status') for f in fields),'Field provenance missing'
    for op in operations:
        assert op['sources'] and op['path'].startswith('/')
        assert all(s['page'] in sources for s in op['sources'])
        assert op['status']!='verified','Use explicit local-contract status, not an unqualified completeness claim'
    independent=json.loads((directory/'independent-paths.json').read_text())
    independent_paths={(x['page'],x['path']) for x in independent};main_paths={(p['url'],x['path']) for p in pages for x in p.get('endpoint_mentions',[])}
    difference=lambda pairs:[{'page':p,'path':x} for p,x in sorted(pairs)]
    reconciliation={'independent_page_path_count':len(independent_paths),'primary_page_path_count':len(main_paths),'independent_missing_from_primary':difference(independent_paths-main_paths),'primary_additions':difference(main_paths-independent_paths),'interpretation':'Independent path discovery has no missing observations; this is not full contract or implementation verification.'}
    (catalog/'reconciliation.json').write_text(json.dumps(reconciliation,ensure_ascii=False,indent=2)+'\n')
    assert not reconciliation['independent_missing_from_primary'],'Unreconciled independent route observations'
    print('Verified source accounting:',len(pages),'pages;',len(fields),'field IDs; independent route delta: 0')
    return reconciliation

if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('--directory',type=Path,default=Path(__file__).resolve().parent);p.add_argument('--snapshot',type=Path);a=p.parse_args();build(a.directory,a.snapshot)
