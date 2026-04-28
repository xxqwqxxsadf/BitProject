import requests

from utils.logger_util import logger

host = "http://101.200.0.217:8080/"

class Request:
    log = logger.getlog()
    #因为log是类属性，所以下面访问的时候需要使用self.log
    #**kwargs是将可以将多个关键字传入，eg：发送get请求时传入一些需要传递的参数，eg usertoken:""...
    def get(self,url,**kwargs):
        self.log.info("发起url请求："+url)
        self.log.info("接口的发送信息：{}".format(kwargs))
        r = requests.get(url,**kwargs)

        self.log.info("接口相应状态码：{}".format(r.status_code))
        # self.log.info("接口中相应到的数据：{}".format(r.json()))    #当请求失败时可能没有返回的json格式，会出现报错。就使用txt格式进行返回显示。
        self.log.info("接口中相应到的数据：{}".format(r.text))

        return r

    def post(self,url,**kwargs):
        self.log.info("发起url请求："+url)
        self.log.info("接口发送的信息：{}".format(kwargs))
        r = requests.get(url,**kwargs)

        self.log.info("接口相应状态码：{}".format(r.status_code))
        self.log.info("接口中得到的数据：{}".format(r.text))

        return r
