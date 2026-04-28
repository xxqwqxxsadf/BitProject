from Utils.logUtils import Logger
from Utils.yamlUtils import read_yaml


class TestRecommend:
    logger = Logger.getlog()

    def test_recommend(self,QQMusicTest):
        recommend_ele = read_yaml(key="recommend")
        recommend = QQMusicTest.win.child_window(auto_id=recommend_ele['auto_id'], control_type=recommend_ele['control_type'])
        recommend.click_input()
        recommend.wait("visible")
        # QQMusicTest.win.print_control_identifiers()
        recommend_txt_ele = recommend_ele['recommend_txt']
        recommend_txt = QQMusicTest.win.child_window(auto_id=recommend_txt_ele['auto_id'], control_type=recommend_txt_ele['control_type'])
        assert recommend_txt.window_text() == "推荐"

        recommend_today_ele = recommend_ele['recommend_today']
        recommend_today = QQMusicTest.win.child_window(auto_id=recommend_today_ele['auto_id'], control_type=recommend_today_ele['control_type'])
        assert recommend_today.window_text() == "今日为你推荐"

        music_support_ele = recommend_ele['music_support']
        music_support = QQMusicTest.win.child_window(auto_id=music_support_ele['auto_id'], control_type=music_support_ele['control_type'])
        assert music_support.window_text() == "你的音乐补给"

    def test_scroll_left(self,QQMusicTest):
        recommend_ele = read_yaml(key="recommend")
        scroll_left_ele = recommend_ele['scroll_left']
        scroll_left = QQMusicTest.win.child_window(auto_id=scroll_left_ele['auto_id'], control_type=scroll_left_ele['control_type'])
        recommend_first_ele = recommend_ele['recommend_first']
        recommend_first = QQMusicTest.win.child_window(auto_id=recommend_first_ele['auto_id'], control_type=recommend_first_ele['control_type'],found_index=0).window_text()    #found_index= 是当有多个匹配目标时，用于指定
        # print(recommend_first.window_text())
        scroll_left.click_input()
        QQMusicTest.win.wait("visible")
        current_first = QQMusicTest.win.child_window(auto_id=recommend_first_ele['auto_id'], control_type=recommend_first_ele['control_type'],found_index=0).window_text()
        assert recommend_first != current_first

    # def test_scroll_right(self,QQMusicTest):





