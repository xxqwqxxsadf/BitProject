import logging
import os
import time


def logger_clear(filename):
    with open(os.getcwd()+"/logs/+filename",mode='w',encoding="utf-8")as f:
        f.truncate()

class infoFilter(logging.Filter):
    def filter(self, record):   #相当于重写父类中的方法。
        return record.levelno == logging.INFO   #过滤需要什么样级别的日志可以输出

class errorFilter(logging.Filter):
    def filter(self, record): return record.levelno == logging.ERROR


class Logger:
    #将方法变成静态的方法，可以直接使用类名进行调用。
   @classmethod
   def getlog(cls):
       cls.logger = logging.getLogger(__name__)
       cls.logger.setLevel(logging.DEBUG)
       LOG_PATH = "./logs"
       if not os.path.exists(LOG_PATH):
           os.makedirs(LOG_PATH)
       now = time.strftime("%Y-%m-%d")
       log_name = LOG_PATH+"/"+now+".log"
       log_info_name = LOG_PATH+"/"+now+"-info.log"
       log_error_name = LOG_PATH+"/"+now+"-error.log"

       all_handler = logging.FileHandler(log_name, encoding='utf-8')
       info_handler = logging.FileHandler(log_info_name, encoding='utf-8')
       error_handler = logging.FileHandler(log_error_name, encoding='utf-8')

       formatter = logging.Formatter('%(asctime)s - %(name)s - %(levelname)s - %(message)s')

       all_handler.setFormatter(formatter)
       info_handler.setFormatter(formatter)
       error_handler.setFormatter(formatter)

       info_handler.addFilter(infoFilter())
       error_handler.addFilter(errorFilter())

       cls.logger.addHandler(all_handler)
       cls.logger.addHandler(info_handler)
       cls.logger.addHandler(error_handler)

       return cls.logger

