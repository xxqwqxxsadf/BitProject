import logging
import os
import time

def logger_clear(filename):
    with open(os.getcwd()+"/logs/+filename",mode="w",encoding='utf-8') as f:
        f.truncate()

#python中继承的写法。日志过滤器
class infoFilter(logging.Filter):
    def filter(self, record):
        #满足info级别的日志
        return record.levelno == logging.INFO

class errorFilter(logging.Filter):
    def filter(self, record):
        return record.levelno == logging.ERROR

class logger:

    #定义一个类方法：相当于java中的static方法。所以方法中不需要传入self参数,传入的是一个class对象
    @classmethod
    def getlog(cls):
        #创建logger记录器中
        cls.logger = logging.getLogger(__name__)
        cls.logger.setLevel(logging.DEBUG)  #将日志输入到文件中使用的是debug，而不是系统默认定义的warning，如果是输出到终端就会判定系统设置的默认日志级别。

        # def getlog(self):
        #     logger = logging.getLogger(self.__class__.__name__)
        #     logger.setLevel(logging.DEBUG)

        # 将日志按照日期分开保存，避免文件日志过大，按照日期和日志级别进行分割

        #创建文件夹，os是python和操作系统之间的操作。
        LOG_PATH = "./logs/"
        if not os.path.exists(LOG_PATH):
            os.makedirs(LOG_PATH)

        '''
        yyyy-mm-dd.log
        yyyy-mm-dd-info.log
        yyyy-mm-dd-error.log
        ...
        '''
        now = time.strftime("%Y-%m-%d")
        log_name = LOG_PATH + now + ".log"
        info_log_name = LOG_PATH + now + "-info.log"
        err_log_name = LOG_PATH + now + "-error.log"

        #文件处理器
        all_handler = logging.FileHandler(log_name,encoding='utf-8')
        info_handler = logging.FileHandler(info_log_name,encoding='utf-8')
        err_handler = logging.FileHandler(err_log_name,encoding='utf-8')

        #创建处理器，将日志输出到流的处理器,将日志输出到控制台上面。
        streamHandle = logging.StreamHandler()

        formatter = logging.Formatter('%(asctime)s - %(name)s - %(levelname)s - %(message)s')

        #将格式添加到文件处理器中
        all_handler.setFormatter(formatter)
        info_handler.setFormatter(formatter)
        err_handler.setFormatter(formatter)
        streamHandle.setFormatter(formatter)

        #添加过滤器，按照日志级别进行过滤
        info_handler.addFilter(infoFilter())
        err_handler.addFilter(errorFilter())

        #将处理器添加到logger中
        cls.logger.addHandler(all_handler)
        cls.logger.addHandler(info_handler)
        cls.logger.addHandler(err_handler)
        # cls.logger.addHandler(streamHandle)

        return cls.logger