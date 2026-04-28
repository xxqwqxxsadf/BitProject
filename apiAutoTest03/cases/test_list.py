import os

import pytest
from jsonschema import validate
from utils.request_util import host, Request
from utils.yaml_util import yaml_read, yaml_write

@pytest.mark.order(2)
class TestList:
    url = host+"blog/getList"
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
          "type": "array",
          "items": {
            "type": "object",
            "required": ["id","title","content","userId","createTime"],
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
    }

    def test_nologin(self):
        r = Request().get(url = self.url)
        assert r.status_code == 401

    def test_login(self):
        token = yaml_read("data.yml","token")
        header=  {
            "user_token": token
        }
        r = Request().get(url = self.url,headers = header)
        validate(instance = r.json(),schema = self.schema)
        assert r.status_code == 200
        assert r.json()["code"] == "SUCCESS"

        blog_id = {
            "blogId": r.json()["data"][0]["id"]
        }
        yaml_write("data.yml",blog_id)


if __name__ == '__main__':
    print(os.getcwd())