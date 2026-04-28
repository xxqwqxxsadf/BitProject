import logging
import math
import time

from pywinauto import mouse

from Utils.logUtils import Logger, logger_clear
from Utils.yamlUtils import read_yaml
from conftest import QQMusicTest


#播放模式转换
def mode_switch(QQMusicTest):
    local_play_ele = read_yaml(key="local_play")
    mode_ele = local_play_ele['mode_switch']
    mode = QQMusicTest.win.child_window(auto_id=mode_ele['auto_id'], control_type=mode_ele['control_type'])
    mode.click_input()

def process_handler(QQMusicTest):
    local_play_ele = read_yaml(key="local_play")
    process_line_ele = local_play_ele['process_line']
    process_line = QQMusicTest.win.child_window(auto_id=process_line_ele['auto_id'],
                                                control_type=process_line_ele['control_type'])
    rec = process_line.rectangle()
    x = rec.right - 8
    y = math.floor((rec.bottom + rec.top) / 2)
    mouse.click(coords=(x, y))


class TestCommon:
    logger = Logger.getlog()

    #程序中logol测试
    def test_log(self,QQMusicTest):
        log_ele = read_yaml(key="logo")
        log = QQMusicTest.win.child_window(auto_id= log_ele['auto_id'], control_type=log_ele['control_type'])
        log.wait("visible")

    #搜索框测试
    def test_search(self,QQMusicTest):
        search_ele = read_yaml(key="search")
        search = QQMusicTest.win.child_window(auto_id=search_ele['auto_id'], control_type=search_ele['control_type'])
        search.wait("visible")
        search.click_input()
        search.type_keys("^a周杰伦")

    #换皮肤功能
    def test_skin(self,QQMusicTest):
        skin_ele = read_yaml(key="skin")
        skin = QQMusicTest.win.child_window(auto_id=skin_ele['auto_id'], control_type=skin_ele['control_type'])
        skin.wait("visible")
        skin.click_input()
        # QQMusicTest.win.print_control_identifiers()
        warn_ele = read_yaml(key="warn")
        warn = QQMusicTest.win.child_window(title=warn_ele['title'], control_type=warn_ele['control_type'])
        assert warn.child_window(title="换肤功能小哥哥正在紧急支持中...", control_type="Text").window_text() == "换肤功能小哥哥正在紧急支持中..."
        warn.close()
        #检查弹窗是否关闭,检查窗口是否关闭不适用assert进行判断
        warn.wait_not("visible")

    #窗口最大化最小化测试
    def test_win(self, QQMusicTest):
        # win_max_ele = read_yaml(key="win_max")
        # win_max = QQMusicTest.win.child_window(auto_id=win_max_ele['auto_id'], control_type=win_max_ele['control_type'])
        # win_max.wait("visible")
        # win_max.click_input()
        # assert win_max.is_maximized()

        win_min_ele = read_yaml(key="win_min")
        win_min = QQMusicTest.win.child_window(auto_id=win_min_ele['auto_id'], control_type=win_min_ele['control_type'])
        win_min.wait("visible")
        win_min.click_input()
        assert QQMusicTest.win.is_minimized()

        QQMusicTest.win.restore()

    def test_import(self,QQMusicTest):
        import_ele = read_yaml(key="import")
        import_music = QQMusicTest.win.child_window(auto_id=import_ele['auto_id'], control_type=import_ele['control_type'])
        import_music.wait("visible")
        import_music.click_input()
        # QQMusicTest.win.print_control_identifiers()

    def test_add_music(self,QQMusicTest):
        add_music_ele = read_yaml(key="add_music")
        add_music = QQMusicTest.win.child_window(title=add_music_ele['title'], control_type=add_music_ele['control_type'])
        add_music.wait("visible")
        add_music_list = add_music.child_window(title="Shell 文件夹视图", auto_id="listview", control_type="Pane")
        add_music_list.click_input()
        add_music_list.type_keys("^a{ENTER}")

        add_music.wait_not("visible")

    #随机播放
    def test_random_play(self,QQMusicTest):
        local_play_ele = read_yaml(key="local_play")
        local_play = QQMusicTest.win.child_window(auto_id=local_play_ele['auto_id'], control_type=local_play_ele['control_type'])
        local_play.click_input()
        #播放全部按钮
        play_all_ele = local_play_ele['play_all']
        play_all = QQMusicTest.win.child_window(title=play_all_ele['title'], auto_id=play_all_ele['auto_id'], control_type=play_all_ele['control_type'])
        for i in range(1,4):
            play_all.click_input()
            process_handler(QQMusicTest)
            #鼠标点击定位
            time.sleep(3)
            #获取当前歌曲名字
            music_ele = local_play_ele['music_name']
            music_name = QQMusicTest.win.child_window(auto_id=music_ele['auto_id'], control_type=music_ele['control_type']).window_text()
            #随机播放可能播放到第二首,所以需要一个循环进行判断。
            if music_name != "Andy阿杜":
                self.logger.info("随机播放歌曲成功")
                return
            else:
                self.logger.info("随机播放歌曲失败")
            self.logger.error("随机播放歌曲功能错误")
            raise Exception("三次随机播放失败")

    def test_loop_play(self,QQMusicTest):
        local_play_ele = read_yaml(key="local_play")
        mode_switch(QQMusicTest)
        play_all_ele = local_play_ele['play_all']
        play_all = QQMusicTest.win.child_window(title=play_all_ele['title'], auto_id=play_all_ele['auto_id'], control_type=play_all_ele['control_type'])
        play_all.click_input()
        # 获取当前歌曲名字
        music_ele = local_play_ele['music_name']
        current_name = QQMusicTest.win.child_window(auto_id=music_ele['auto_id'],
                                                  control_type=music_ele['control_type']).window_text()
        for i in range(1,4):
            play_all.click_input()
            #鼠标点击定位
            process_handler(QQMusicTest)
            time.sleep(3)
            #获取第二首歌曲名字
            music_ele = local_play_ele['music_name']
            last_name = QQMusicTest.win.child_window(auto_id=music_ele['auto_id'], control_type=music_ele['control_type']).window_text()
            if last_name == current_name:
                self.logger.info("第一次循环播放成功")
                if i == 3:
                    self.logger.info("三次循环成功")
                    return
            else:
                break
        raise Exception("循环播放功能测试不通过")

    def test_order_play(self,QQMusicTest):
        mode_switch(QQMusicTest)
        local_play_ele = read_yaml(key="local_play")
        music_list = QQMusicTest.win.child_window(auto_id=local_play_ele['music_list']['auto_id'], control_type=local_play_ele['music_list']['control_type'])
        list_mid = music_list.rectangle().mid_point()
        mouse.scroll(coords=list_mid,wheel_dist=-500)
        music_count = len(music_list.children())
        music = music_list.get_item(row=music_count-1).rectangle().mid_point()
        #获取当前歌曲名字
        music_ele = local_play_ele['music_name']
        current_name = QQMusicTest.win.child_window(auto_id=music_ele['auto_id'],
                                                    control_type=music_ele['control_type']).window_text()
        mouse.double_click(coords=music)
        #点击进度条
        process_handler(QQMusicTest)
        time.sleep(3)
        last_name = QQMusicTest.win.child_window(auto_id=music_ele['auto_id'],
                                                    control_type=music_ele['control_type']).window_text()
        # if last_name == "2002年的第一场雪":
        #     self.logger.info("顺序播放歌曲")
        # else:
        #     self.logger.error("顺序播放功能测试失败")
        #     raise Exception("测试失败")
        assert last_name == current_name

    def test_control_play(self,QQMusicTest):
        #暂停播放开关
        control_ele = read_yaml(key = "control_play")
        control_play = QQMusicTest.win.child_window(auto_id=control_ele['auto_id'],control_type=control_ele['control_type'])
        process_ele = read_yaml(key="进度")
        process = QQMusicTest.win.child_window(auto_id=process_ele['auto_id'],control_type=process_ele['control_type'])
        first_process = process.rectangle()
        control_play.click_input()
        time.sleep(3)
        second_process = process.rectangle()
        control_play.click_input()
        time.sleep(3)
        third_process = process.rectangle()
        assert first_process.right != second_process.left
        assert second_process.right != third_process.left

