package com.demo;

import com.github.dockerjava.api.model.Device;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.bouncycastle.asn1.BEROctetString;
import org.example.comment.Utils;
import org.example.test.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;

@Epic("问卷考试系统自动化测试")
@Feature("端到端核心流程")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

public class AllureTest {
    private static LoginPage loginPage;
    private static RegisterPage registerPage;
    private static PublicSpace publicSpace;
    private static HomePage homePage;
    private static Project projectPage;
    private static ExercisePage exercisePage;
    private static MyBankPage myBankPage;
    private static TempCenter tempCenter;
    private static DictPage dictPage;
    private static JobrolePage jobrolePage;
    private static SettionPage settionPage;


    @BeforeAll
    static void setUp(){
        loginPage = new LoginPage();
    }

    @Test
    @Order(1)
    @Description("验证登录页面核心元素是否正确展示")
    void checkLoginPageRight(){
        loginPage.checkPageRight();
    }

    @Test
    @Order(2)
    @Description("验证注册页面是否正确")
    void checkRegisterPageRight(){
        loginPage.registerPage();
        registerPage = new RegisterPage();
        registerPage.RightPage();
    }

    @Test
    @Order(3)
    @Description("验证注册失败功能")
    void RegisterFailTest(){
        registerPage.RegisterFail();
    }

    /*    @Test
    @Order(4)
    @Description("验证注册成功")
    void RegisterSuccessTest(){
        registerPage.RegisterSuccess();
    }*/

    @Test
    @Order(5)
    @Description("验证返回登录页面按钮功能")
    void checkReturnButtonTest(){
        registerPage.ReturnButton();
    }

    @Test
    @Order(6)
    @Description("验证登录失败")
    void loginFailTest() throws InterruptedException {
        loginPage.checkPageRight();
        loginPage.loginFail();
    }

    @Test
    @Order(7)
    @Description("验证登录成功")
    void loginSuccessTest() throws InterruptedException {
        loginPage.loginSuccess();
    }

    @Test
    @Order(8)
    @Description("验证登陆成功以后版本按钮")
    void publicVersionTest() throws InterruptedException {
        publicSpace = new PublicSpace();
        publicSpace.getPage();
        publicSpace.refresh();
        publicSpace.checkVersion();
    }

    @Test
    @Order(9)
    @Description("验证登录成功以后设置按钮")
    void publicSettionTest() throws InterruptedException {
//        publicSpace.checkVersion();
        publicSpace.setting();
    }

    @Test
    @Order(10)
    @Description("验证未登录状态下访问其他页面是否会跳转到登陆界面")
    void BeforeTest() throws InterruptedException {
        new BeforeLogin().test();
    }

    @Test
    @Order(11)
    @Description("验证首页页面主要元素")
    void HomePageCheckTest() throws InterruptedException {
        homePage = new HomePage();
        homePage.checkPageRight();
    }

    @Test
    @Order(12)
    @Description("验证我的项目页面元素")
    void ProjectCheckTest() throws InterruptedException {
        projectPage = new Project();
        projectPage.checkPageRight();
    }

    @Test
    @Order(13)
    @Description("验证我的联系页面元素")
    void exerciseCheckTest() throws InterruptedException {
        exercisePage = new ExercisePage();
        exercisePage.checkPageRight();
    }

    @Test
    @Order(14)
    @Description("验证我的练习列设置功能")
    void exerciselistTest() throws InterruptedException {
        exercisePage.listSetting();
    }

    @Test
    @Order(15)
    @Description("验证我的练习中题库中练习操作")
    void exerciseTest() throws InterruptedException {
        exercisePage.ExerciseTest();
    }

    @Test
    @Order(16)
    @Description("验证我的练习中是否添加刚才的练习题库，并验证操作中的删除操作")
    void exerciseDeleteTest() throws InterruptedException {
        exercisePage.deleteTest();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[4]/div")).click();
    }

    @Test
    @Order(17)
    @Description("验证我的题库中主要元素的出现")
    void mybankPageCheckTest() throws InterruptedException {
        myBankPage = new MyBankPage();
        myBankPage.checkPage();
    }

    @Test
    @Order(18)
    @Description("验证新建题库失败场景")
    void mybankPageNewFail() throws InterruptedException {
        myBankPage.newTestFail();
    }

    @Test
    @Order(19)
    @Description("验证新建题库成功场景")
    void mybankPageNewSuccess() throws InterruptedException {
        myBankPage.newTestSuccess();
    }

    @Test
    @Order(20)
    @Description("验证题库操作中文本导入功能")
    void createProblemTest() throws InterruptedException {
        myBankPage.createProblem();
    }

    @Test
    @Order(21)
    @Description("验证题库操作中试题管理功能")
    void mybankPageManage() throws InterruptedException {
        myBankPage.manage();
    }

    @Test
    @Order(22)
    @Description("验证题库删除功能")
    void mybankDeleteTest() throws InterruptedException {
        myBankPage.deleteFirstTest();
    }

    @Test
    @Order(23)
    @Description("验证题库的搜索功能")
    void mybankSearchTest() throws InterruptedException {
        myBankPage.searchLastTest();
    }

    @Test
    @Order(24)
    @Description("验证模板广场页面主要元素")
    void tempPageTest() throws InterruptedException {
        tempCenter = new TempCenter();
        tempCenter.checkPage();
    }

    @Test
    @Order(25)
    @Description("验证模板广场中添加模板功能")
    void tempPageCreateTest() throws InterruptedException {
        tempCenter.createPrivateExample();
    }

/*    @Test
    @Order(26)
    @Description("验证模板广场中搜索功能")
    //TODO只能搜索到私有广场中的
    void tempCenterSearhTest() throws InterruptedException {

    }*/

    @Test
    @Order(27)
    @Description("验证字典管理页面元素")
    void DicPageCheckTest() throws InterruptedException {
        dictPage = new DictPage();
        dictPage.checkPage();
    }

    @Test
    @Order(28)
    @Description("验证字典管理中一页存放多少条数据")
    void DicPageListTest() throws InterruptedException {
        dictPage.listTest();
    }

    @Test
    @Order(29)
    @Description("验证字典管理中新建字典失败提示提示是否正常显示")
    void DicPageCreateFailTest() throws InterruptedException {
        dictPage.createFail();
    }

    @Test
    @Order(30)
    @Description("验证字典管理中新建字典成功是否正常显示")
    void DicPageCreateSuccessTest() throws InterruptedException {
        dictPage.createSuccess();
    }

    @Test
    @Order(31)
    @Description("验证字典管理中对字典操作栏中的操作是否可以正常使用")
    void DicPageAddDictTest() throws InterruptedException {
        dictPage.addDictTest();
    }

    @Test
    @Order(32)
    @Description("验证字典管理中新建字典成功是否正常显示")
    void JobPageCheckTest() throws InterruptedException {
        jobrolePage = new JobrolePage();
        jobrolePage.checkPage();
    }

    @Test
    @Order(33)
    @Description("新建岗位测试，存在创建失败and创建成功")
    void JobCreateTest() throws InterruptedException {
        jobrolePage.createNew();
    }

    @Test
    @Order(34)
    @Description("验证个人设置中页面是否正确显示")
    void SettionPageCheckTest() throws InterruptedException {
        settionPage = new SettionPage();
        settionPage.checkPage();
    }

    @Test
    @Order(35)
    @Description("验证个人设置中基本设置中修改基本设置功能是否正常")
    void SettionPage1Test() throws InterruptedException {
        settionPage.updateSettion();
    }

    @Test
    @Order(36)
    @Description("验证个人设置中安全设置页面功能")
    void SettionPage2Test() throws InterruptedException {
        settionPage.checkSettion1();
    }
    @Test
    @Order(37)
    @Description("验证个人设置中ai设置页面功能")
    void SettionPage3Test() throws InterruptedException {
        settionPage.checkSettion2();
    }
}
