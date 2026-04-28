import pytest
from jsonschema import validate
from utils.request_util import host, Request
from utils.yaml_util import yaml_read


class TestGetAuthor:
    url = host + "user/getAuthorInfo"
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
          "type": ["object","null"],
          "required": ["id","userName","githubUrl"],
          "additionalProperties": False,
          "properties": {
            "id": {
              "type": "number"
            },
            "userName": {
              "type": "string"
            },
            "githubUrl": {
              "type": "string"
            }
          }
        }
      }
    }

    def test_nologin(self):
        r = Request().get(url = self.url+"?blogId=1")
        assert r.status_code == 401

    @pytest.mark.parametrize("blogId,code",[(yaml_read("data.yml","blogId"),"SUCCESS"),
                             ("","FAIL"),
                             ("string","FAIL"),
                             (-11,"FAIL")]
    )
    def test_login(self,blogId,code):
        headers = {
            "user_token":yaml_read("data.yml","token")
        }
        params = {
            "blogId":blogId
        }
        r = Request().post(url = self.url,headers = headers,params = params)
        validate(instance = r.json(), schema = self.schema)
        assert r.json()["code"] == code