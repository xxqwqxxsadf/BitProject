import pytest
from jsonschema import validate
from utils.request_util import host, Request
from utils.yaml_util import yaml_read


class TestAdd:
    url = host+"blog/add"
    schema = {
      "type": "object",
      "required": ["code","errMsg","data"],
      "properties": {
        "code": {
          "type": "string"
        },
        "errMsg": {
          "type": ["string","null"]
        },
        "data": {
          "type": ["boolean","null"]
        }
      }
    }

    def test_nologin(self):
        r = Request().get(url = self.url)
        assert r.status_code == 401

    @pytest.mark.parametrize("data", [
        {
            "title": "",
            "content": "sdfas"
        },{
            "title":"sdfsa",
            "content":""
        },{
            "title":"",
            "content":""
    }
    ])
    def test_login_fail(self,data):
        headers = {
            "user_token" : yaml_read("data.yml","token")
        }
        json = {
            "userId":yaml_read("data.yml","userId"),
            "title": data["title"],
            "content": data["content"]
        }
        r = Request().post(url = self.url, json = json, headers = headers)
        validate(instance=r.json(),schema=self.schema)
        assert r.json()["code"] == "FAIL"

    @pytest.mark.parametrize("data", [
        {
            "title":"自动化接口测试——添加链接",
            "content":"[百度链接](http://www.baidu.com \"百度链接\")"
        },{
            "title":"自动化接测试———添加博客",
            "content":"测试添加"
        },{
            "title":"自动化接口测试———添加网页图片",
            "content":"##在这里写下一篇博客![](https://ts4.tc.mm.bing.net/th/id/OIP-C.jigyRidvrSwB6NDjALtFQAHaD_?rs=1&pid=ImgDetMain&o=7&rm=3)"
        }
    ])
    def test_login_success(self,data):
        url = self.url
        headers = {
            "user_token" : yaml_read("data.yml","token")
        }
        json = {
            "userId": yaml_read("data.yml","userId"),
            "title": data["title"],
            "content": data["content"]
        }
        r = Request().post(url = url,headers = headers, json = json)
        validate(instance = r.json(),schema = self.schema)
        assert r.json()["code"] == "SUCCESS"


