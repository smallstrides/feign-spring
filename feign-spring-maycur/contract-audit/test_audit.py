"""Offline parser contract tests using small independent HTML/Markdown fixtures."""
import unittest
from audit import article_html, blocks, endpoint_mentions, parse_fields, parse_page

class AuditParserTest(unittest.TestCase):
    def html(self, text):
        return article_html(('<section class="markdown-section">'+text+'</section>').encode())[0]

    def test_multiple_methods_on_one_page(self):
        article=self.html('<h1>Callbacks</h1><h2>接口地址</h2><pre>/api/openapi/callback</pre><h2>请求类型</h2><pre>GET</pre><h2>接口地址</h2><pre>/api/openapi/callback</pre><h2>请求类型</h2><pre>PUT</pre>')
        found=[m for m in endpoint_mentions(blocks(article)) if m['definition']]
        self.assertEqual([['GET'],['PUT']],[x['methods'] for x in found])

    def test_inline_method_and_no_leading_slash(self):
        article=self.html('<h2>接口地址</h2><pre>POST api/platform/forms/{code}</pre>')
        found=endpoint_mentions(blocks(article))[0]
        self.assertEqual('/api/platform/forms/{code}',found['path'])
        self.assertEqual(['POST'],found['methods'])

    def test_missing_method_is_not_guessed(self):
        article=self.html('<h2>接口地址</h2><pre>/api/openapi/query</pre><h2>请求参数</h2><p>Read records</p>')
        self.assertEqual([],endpoint_mentions(blocks(article))[0]['methods'])

    def test_reference_is_not_a_new_operation(self):
        article=self.html('<h2>说明</h2><p>See /api/openapi/auth/login for authentication.</p>')
        self.assertFalse(endpoint_mentions(blocks(article))[0]['definition'])

    def test_child_fields_and_rowspan_are_retained(self):
        article=self.html('<h2>请求参数</h2><table><tr><th>字段名称</th><th>子字段名称</th><th>字段类型</th><th>是否必填</th></tr><tr><td rowspan="2">timeRange</td><td>startDate</td><td>Long</td><td>是</td></tr><tr><td>endDate</td><td>Long</td><td>否</td></tr></table>')
        fields,_,_=parse_fields('https://example.invalid/page.html',blocks(article))
        self.assertEqual(['timeRange.startDate','timeRange.endDate'],[f['path'] for f in fields])
        self.assertEqual(['request','request'],[f['role'] for f in fields])

    def test_raw_markdown_and_linked_schema(self):
        raw=b'# Payment account\n\n## Request\n\n| Field | Type |\n| --- | --- |\n| account | [Account](account.md) |\n'
        article,kind=article_html(raw)
        self.assertEqual('markdown',kind)
        self.assertEqual(1,len(article.select('table')))

    def test_sidebar_is_not_source_evidence(self):
        raw=b'<div class="book-summary"><h2>Interface address</h2><pre>POST /api/fake</pre></div><section class="markdown-section"><h1>Guide</h1></section>'
        article,_=article_html(raw)
        self.assertEqual([],endpoint_mentions(blocks(article)))

    def test_openapi_prefix_is_not_truncated_to_api(self):
        article=self.html('<h2>接口地址</h2><pre>GET /openapi/carmileage/detail/{code}</pre>')
        found=endpoint_mentions(blocks(article))[0]
        self.assertEqual('/openapi/carmileage/detail/{code}',found['path'])

    def test_endpoint_in_table_is_not_skipped(self):
        article=self.html('<h2>接口地址</h2><table><tr><td>POST</td><td>/api/openapi/from-table</td></tr></table>')
        found=endpoint_mentions(blocks(article))[0]
        self.assertEqual('/api/openapi/from-table',found['path'])
        self.assertEqual(['POST'],found['methods'])

    def test_shared_method_applies_to_later_addresses(self):
        article=self.html('<h2>请求方式</h2><pre>POST</pre><h2>接口地址</h2><pre>api/openapi/one</pre><h2>请求参数</h2><p>Fields</p><h2>接口地址</h2><pre>api/openapi/two</pre>')
        found=endpoint_mentions(blocks(article))
        self.assertEqual([['POST'],['POST']],[x['methods'] for x in found])

    def test_fixed_route_without_api_prefix(self):
        article=self.html('<h2>接口信息</h2><pre>POST /form/{formType}/tasks</pre>')
        found=endpoint_mentions(blocks(article))[0]
        self.assertEqual('/form/{formType}/tasks',found['path'])
        self.assertTrue(found['definition'])

    def test_operation_metadata_in_list_items(self):
        article=self.html('<h2>接口信息</h2><ul><li>请求方法：POST</li><li>请求路径：/form/{formType}/tasks</li></ul>')
        found=endpoint_mentions(blocks(article))[0]
        self.assertEqual('/form/{formType}/tasks',found['path'])
        self.assertEqual(['POST'],found['methods'])

    def test_variable_column_wins_over_display_label(self):
        article=self.html('<h2>请求参数</h2><table><tr><th>字段名</th><th>变量名</th><th>必填</th><th>类型</th></tr><tr><td>业务对象ID</td><td>definitionCode</td><td>是</td><td>string</td></tr></table>')
        fields,_,_=parse_fields('https://example.invalid',blocks(article))
        self.assertEqual('definitionCode',fields[0]['name'])

if __name__=='__main__':unittest.main()
