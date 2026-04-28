import pytest
from jsonschema import validate
from utils.request_util import host, Request
from utils.yaml_util import yaml_read, yaml_write


class TestDetail:
    url = host + "blog/getBlogDetail"
    # ?blogId=1
    schema = {
      "type": "object",
      "required": ["code","errMsg","data"],
      "additionalProperties": False,
      "properties": {
        "code": {
          "type": "string"
        },
        "errMsg": {
          "type": ["string","null"]
        },
        "data": {
          "type": "object",
          "required": ["id","title","content","userId","createTime"],
          "additionalProperties": False,
          "properties": {
            "id": {
              "type": "number"
            },
            "title": {
              "type": "string"
            },
            "content": {
              "type": "string"
            },
            "userId": {
              "type": "number"
            },
            "createTime": {
              "type": "string"
            }
          }
        }
      }
    }
    def test_nologin(self):
        r = Request().get(url = self.url+"?blogId=1")
        assert r.status_code == 401

    def test_login(self):
        url = self.url + "?blogId=" + str(yaml_read("data.yml","blogId"))
        # token = yaml_read("data.yml","token")
        header = {
            "user_token": yaml_read("data.yml","token")
        }
        r = Request().get(url = url,headers = header)
        validate(instance = r.json(),schema = self.schema)
        assert r.json()["code"] == "SUCCESS"

    @pytest.mark.parametrize("blogId",["","String"])
    def test_detail_fail(self,blogId):
        url = self.url
        params = {
            "blogId": blogId
        }
        headers = {
            "user_token": yaml_read("data.yml","token")
        }
        r = Request().get(url = url,params = params,headers = headers)
        assert r.json()["code"] == "FAIL"




