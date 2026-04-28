import os
from idlelib.iomenu import encoding

import yaml

def yaml_write(filename,data):
    with open(os.getcwd()+"/data/"+filename,"a+",encoding = "utf-8") as f: #os。getcwd方法是获取当前文件路径，使用a+是追加
        yaml.safe_dump(data, f) #将数据data以yaml格式写入到f文件中

def yaml_read(filename,key):
    with open(os.getcwd()+"/data/"+filename,"r",encoding = "utf-8") as f:
        return yaml.safe_load(f)[key]


def yaml_clear(filename):
    with open(os.getcwd()+"/data/"+filename,"w",encoding = "utf-8") as f:
        f.truncate()


if __name__ == '__main__':
    print(os.getcwd())