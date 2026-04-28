import pytest
from jsonschema import validate
from utils.request_util import host, Request
from utils.yaml_util import yaml_read


class TestGetUserInfo:
    url = host + "user/getUserInfo"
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
        r = Request().get(url = self.url + "?userId=1")
        assert r.status_code == 401

    @pytest.mark.parametrize("userId,code",[(1,"SUCCESS"),("","FAIL"),("string","FAIL"),(9999999,"SUCCESS"),(-1,"SUCCESS")])
    def test_login(self,userId,code):
        headers = {
            "user_token":yaml_read("data.yml","token")
        }
        params = {
            "userId": userId
        }
        r = Request().get(url = self.url, params = params, headers = headers)
        validate(instance = r.json(),schema = self.schema)
        assert r.json()["code"] == code