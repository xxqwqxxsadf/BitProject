"""
登录统一自动化测试
url:http://101.200.0.217:8080/  post

"""
import re

import pytest
from jsonschema import validate
from utils.request_util import host,Request
from utils.yaml_util import yaml_write

@pytest.mark.order(1)
class TestLogin:
    url = host + "user/login"
    schema = {
            "type": "object",
            "required": ["code", "errMsg", "data"],
            "additionalProperties": False,
            "properties": {
                "code": {
                    "type": "string"
                },
                "errMsg": {
                    "type": ["null","string"]
                },
                "data": {
                    "type": ["object","null"]   #列表中不能使用None
                }
            }
    }

    @pytest.mark.parametrize("login",[
        {
            "username": "zhangsan",
            "password": "1111111",
            "errMsg":"用户密码错误"
        },
        {
            "username":"zhang",
            "password":"123456",
            "errMsg":"用户不存在"
        },
        {
            "username":"",
            "password":"",
            "errMsg":"密码长度不能小于5"
        },
        {
            "username":"",
            "password":"123456",
            "errMsg": "用户不存在"
        },
        {
            "username":"zhagnsan",
            "password":"",
            "errMsg": "密码长度不能小于5"
        },
        {
            "username":"zhang",
            "password":"111111",
            "errMsg": "用户不存在"
        },
        {
            "username":"xiaoxiaoxiaoxiaoxiaoxiaoxiaoxiaoxiaoxiaoxiaoxiaoxiaoxiaoxiao",
            "password":"123456",
            "errMsg":"length must be between 0 and 20"
        },
        {
            "username":"zhangsan",
            "password":"111111111111111111111111111111111111111111111111111111111111111111111111",
            "errMsg":"用户密码错误"
        }
    ])
    def test_login_fail(self,login):
        data = {
            "userName": login["username"],
            "password": login["password"]
        }

        r = Request().post(url = self.url, json = data)
        validate(instance = r.json(),schema = self.schema)
        assert r.json()["code"] == "FAIL"
        assert r.json()["errMsg"] == login["errMsg"]
        assert r.json()["data"] is None

    @pytest.mark.parametrize("login",[
        {
            "username": "zhangsan",
            "password": "123456",
        },
        {
            "username": "lisi",
            "password": "123456"
        }
    ])
    def test_login_success(self,login):
        data = {
            "userName": login["username"],
            "password": login["password"]
        }

        r = Request().post(url = self.url, json = data)
        validate(instance = r.json(),schema = self.schema)

        assert r.json()["code"] == "SUCCESS"
        assert r.json()["errMsg"] is None
        #re用于正则表达式模块进行匹配机制。
        assert re.match('\S{50,}',r.json()["data"]["token"])
        print(r.json()["data"]["token"])

        yaml_write("data.yml",r.json()["data"]) #对yaml文件进行操作。

