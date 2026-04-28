import os

import yaml


def read_yaml(key):
    with open(os.getcwd()+"/data/data.yml",mode='r',encoding='utf-8') as f:
        return yaml.safe_load(f)[key]

def write_yaml(data):
    with open(os.getcwd()+"/data/data.yml",mode='a+',encoding='utf-8') as f:
        yaml.dump(data,f)