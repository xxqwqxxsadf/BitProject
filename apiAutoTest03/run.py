from utils.logger_util import logger

if __name__ == '__main__':
    log = logger.getlog()
    log.info("发起url请求：")
    log.info("__info__")
    log.error("__error__")