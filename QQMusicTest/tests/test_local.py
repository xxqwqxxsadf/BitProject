import math
from pywinauto import mouse
from Utils.yamlUtils import read_yaml


class TestLocal:
    def test_local_page(self,QQMusicTest):
        local_download_ele = read_yaml(key = "local_play")
        local_download = QQMusicTest.win.child_window(auto_id=local_download_ele['auto_id'],control_type=local_download_ele['control_type'])
        local_download.chick_input()
        QQMusicTest.win.wait("visible")

        local_text_ele = local_download_ele['local_music']
        local_text = QQMusicTest.win.child_window(auto_id=local_text_ele['auto_id'], control_type=local_text_ele['control_type']).window_text()
        assert local_text == "本地音乐"

    def test_like(self,QQMusicTest):
        local_page = read_yaml(key = "local_play")
        local_like_ele = local_page['music_list']
        local_like_list = QQMusicTest.win.child_window(auto_id=local_like_ele['auto_id'], control_type=local_like_ele['control_type'])
        count_list = local_like_list.item_count()
        for i in range(0,count_list):
            if i!= 0 and i%6 == 0:
                mouse.scroll(coords=(local_like_list.rectangle().mid_point()),wheel_dist=-500)
            point = local_like_list.get_item(row=i).rectangle()
            mouse.click(coords=(point.left+22,math.floor((point.bottom+point.top)/2)))
    #
    # def process_line(self,QQMusicTest): #检查播放按钮和进度条的关联关系，播放按钮是否控制播放开关。
    #
        #child_window(auto_id="QQMusic.background.body.bodyRight.controlBox.play2.play", control_type="Button")

