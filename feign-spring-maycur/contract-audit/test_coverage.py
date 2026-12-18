"""Exercise the source-to-code gate with independent minimal fixtures and deliberate omissions."""
import json,tempfile,unittest
from pathlib import Path
from coverage import verify

class ContractCoverageTest(unittest.TestCase):
    def setUp(self):
        self.temp=tempfile.TemporaryDirectory();self.repo=Path(self.temp.name);self.directory=self.repo/'audit';self.catalog=self.directory/'catalog';self.catalog.mkdir(parents=True)
        self.source=self.repo/'feign-spring-maycur/src/main/java/example';self.source.mkdir(parents=True)
        (self.source/'Api.java').write_text('package example; @FeignClient interface Api { @GetMapping("/api/example") Response query(); }')
        (self.source/'Response.java').write_text('package example; class Response { private String code; public String getCode() {return code;} }')
        self.url='https://example.invalid/contract.html'
        def put(path,value):path.write_text(json.dumps(value))
        put(self.directory/'snapshot-manifest.json',{'pages':[{'url':self.url,'sha256':'snapshot'}]})
        put(self.catalog/'fields.json',[{'id':'row-1','page':self.url}])
        put(self.catalog/'examples.json',[{'page':self.url,'status':'parsed','shape':{'':['object'],'code':['string']}}])
        put(self.catalog/'operations.json',[{'method':'GET','path':'/api/example','sources':[{'page':self.url}]}])
        put(self.catalog/'summary.json',{'code_operations':0,'contract_verified_operations':0})
        self.review={'source_url':self.url,'source_sha256':'snapshot','api':'example.Api','method':'GET','path':'/api/example','field_bindings':{'row-1':'example.Response#code'},'example_bindings':{'code':'example.Response#code'},'test_suite':'example.ApiTest','tests':['returnsCode']}
        put(self.directory/'contract-reviews.json',[self.review])
        self.results=self.repo/'feign-spring-maycur/build/test-results/test';self.results.mkdir(parents=True)
        (self.results/'TEST-example.ApiTest.xml').write_text('<testsuite><testcase name="returnsCode"/></testsuite>')

    def tearDown(self):self.temp.cleanup()

    def test_reviewed_source_and_java_fields_can_pass(self):
        verify(self.directory,self.repo)
        self.assertEqual('verified_local_contract',json.loads((self.catalog/'coverage.json').read_text())[0]['status'])

    def test_new_source_field_blocks_completion(self):
        (self.catalog/'fields.json').write_text(json.dumps([{'id':'row-1','page':self.url},{'id':'new-row','page':self.url}]))
        with self.assertRaisesRegex(AssertionError,'Unbound'):verify(self.directory,self.repo)

    def test_removed_java_field_blocks_completion(self):
        (self.source/'Response.java').write_text('package example; class Response {}')
        with self.assertRaises(AssertionError):verify(self.directory,self.repo)

    def test_source_snapshot_change_blocks_completion(self):
        self.review['source_sha256']='different';(self.directory/'contract-reviews.json').write_text(json.dumps([self.review]))
        with self.assertRaisesRegex(AssertionError,'source version'):verify(self.directory,self.repo)

    def test_linked_source_fields_must_be_bound(self):
        linked='https://example.invalid/model.html'
        manifest={'pages':[{'url':self.url,'sha256':'snapshot'},{'url':linked,'sha256':'linked'}]}
        (self.directory/'snapshot-manifest.json').write_text(json.dumps(manifest))
        self.review['additional_sources']=[{'url':linked,'sha256':'linked'}]
        (self.directory/'contract-reviews.json').write_text(json.dumps([self.review]))
        (self.catalog/'fields.json').write_text(json.dumps([{'id':'row-1','page':self.url},{'id':'linked-row','page':linked}]))
        with self.assertRaisesRegex(AssertionError,'Unbound'):verify(self.directory,self.repo)
        self.review['field_bindings']['linked-row']='example.Response#code'
        (self.directory/'contract-reviews.json').write_text(json.dumps([self.review]))
        verify(self.directory,self.repo)

    def test_each_example_has_independent_bindings(self):
        example={'id':'request','page':self.url,'status':'parsed','shape':{'':['object'],'code':['string']}}
        other=dict(example,id='response')
        (self.catalog/'examples.json').write_text(json.dumps([example,other]))
        self.review.pop('example_bindings')
        self.review['example_bindings_by_id']={'request':{'code':'example.Response#code'}}
        (self.directory/'contract-reviews.json').write_text(json.dumps([self.review]))
        with self.assertRaisesRegex(AssertionError,'Unbound source example'):verify(self.directory,self.repo)
        self.review['example_bindings_by_id']['response']={'code':'example.Response#code'}
        (self.directory/'contract-reviews.json').write_text(json.dumps([self.review]))
        verify(self.directory,self.repo)

    def test_multicontract_page_requires_explicit_exclusion_reasons(self):
        (self.catalog/'fields.json').write_text(json.dumps([{'id':'row-1','page':self.url},{'id':'callback-row','page':self.url}]))
        self.review['excluded_field_rows']={'callback-row':''}
        (self.directory/'contract-reviews.json').write_text(json.dumps([self.review]))
        with self.assertRaisesRegex(AssertionError,'scope reason'):verify(self.directory,self.repo)
        self.review['excluded_field_rows']['callback-row']='Inbound callback explicitly deferred by user.'
        (self.directory/'contract-reviews.json').write_text(json.dumps([self.review]))
        verify(self.directory,self.repo)
        self.review['excluded_field_rows']['row-1']='Cannot exclude a bound row.'
        (self.directory/'contract-reviews.json').write_text(json.dumps([self.review]))
        with self.assertRaisesRegex(AssertionError,'both bound and excluded'):verify(self.directory,self.repo)

    def test_array_root_binding_requires_a_real_request_body_parameter(self):
        source=self.source/'Api.java'
        source.write_text('package example; @FeignClient interface Api { @PostMapping("/api/example") Response query(@RequestBody List<Response> request); }')
        self.review['method']='POST';self.review['field_bindings']['row-1']='example.Api#query(request)'
        (self.catalog/'operations.json').write_text(json.dumps([{'method':'POST','path':'/api/example','sources':[{'page':self.url}]}]))
        (self.directory/'contract-reviews.json').write_text(json.dumps([self.review]))
        (self.results/'TEST-example.ApiTest.xml').write_text('<testsuite><testcase name="returnsCode"/></testsuite>')
        verify(self.directory,self.repo)
        source.write_text(source.read_text().replace('@RequestBody ',''))
        with self.assertRaisesRegex(AssertionError,'Request-root parameter missing'):verify(self.directory,self.repo)

    def test_combined_source_row_requires_every_expanded_java_field(self):
        self.review['field_bindings']['row-1']=['example.Response#code','example.Response#message']
        (self.directory/'contract-reviews.json').write_text(json.dumps([self.review]))
        with self.assertRaises(AssertionError):verify(self.directory,self.repo)
        (self.source/'Response.java').write_text('package example; class Response { private String code; private String message; }')
        (self.results/'TEST-example.ApiTest.xml').write_text('<testsuite><testcase name="returnsCode"/></testsuite>')
        verify(self.directory,self.repo)
        self.review['field_bindings']['row-1']=[]
        (self.directory/'contract-reviews.json').write_text(json.dumps([self.review]))
        with self.assertRaisesRegex(AssertionError,'Empty field binding'):verify(self.directory,self.repo)

    def test_path_parameter_binding_requires_a_declared_annotated_parameter(self):
        source=self.source/'Api.java'
        source.write_text('package example; @FeignClient interface Api { @GetMapping("/api/example/{code}") Response query(@PathVariable("code") String code); }')
        self.review['path']='/api/example/{code}';self.review['field_bindings']['row-1']='example.Api#query(code)'
        (self.catalog/'operations.json').write_text(json.dumps([{'method':'GET','path':self.review['path'],'sources':[{'page':self.url}]}]))
        (self.directory/'contract-reviews.json').write_text(json.dumps([self.review]))
        (self.results/'TEST-example.ApiTest.xml').write_text('<testsuite><testcase name="returnsCode"/></testsuite>')
        verify(self.directory,self.repo)
        source.write_text(source.read_text().replace('@PathVariable("code") ',''))
        with self.assertRaisesRegex(AssertionError,'Request-root parameter missing'):verify(self.directory,self.repo)

if __name__=='__main__':unittest.main()
