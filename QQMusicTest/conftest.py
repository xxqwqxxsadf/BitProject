from idlelib.multicall import APPLICATION_GONE

import pytest
import yaml
from pywinauto import Application

from Utils.yamlUtils import read_yaml, write_yaml


class QQmusicApp:
    def __init__(self):
        self.app_path = r"D:\桌面\bit\gui-auto-test-master\工具\qqmusic\qqmusic\QQMusic.exe"    #这里修改文件路劲
        self.yaml_path = r"/data/data.yml"
        self.process = None
        self.app = None
        self.win = None

    # def write_yaml(self,filename,data):
    #     with open(filename,mode='w',encoding="utf-8") as f:
    #         yaml.safe_dump(data,f)

    # def read_yaml(self,filename,key):
    #     with open(filename,mode='r',encoding="utf-8") as f:
    #         return yaml.safe_load(f)[key]

    def launch(self):
        process = read_yaml(key="process")
        try:
            self.app = Application("uia").connect(process = process)
        except Exception as e:
            self.app = Application("uia").start(self.app_path)
            data = {
                "process": self.app.process
            }
            write_yaml(data=data)
        self.win = self.app.window(title="QQMusic")
        self.win.wait("visible")
        # self.win.print_control_identifiers()

    def close(self):
        self.win.close()

@pytest.fixture(scope="session")
def QQMusicTest():
    QQMusicApp = QQmusicApp()
    QQMusicApp.launch()
    yield QQMusicApp

    # QQMusicApp.close()

