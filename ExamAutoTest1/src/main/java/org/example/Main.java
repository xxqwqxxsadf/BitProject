package org.example;

import org.example.test.*;

import static org.example.comment.Utils.driver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        LoginPage loginPage = new LoginPage();
        loginPage.test();

        PublicSpace publicSpace = new PublicSpace();
        publicSpace.test();

        BeforeLogin beforeLogin = new BeforeLogin();
        beforeLogin.test();

        HomePage homePage = new HomePage();
        homePage.checkPageRight();

        Project project = new Project();
        project.test();

        ExercisePage exercisePage = new ExercisePage();
        exercisePage.test();

        //TODO添加屏幕照片
        MyBankPage myBankPage = new MyBankPage();
        myBankPage.test();

        TempCenter tempCenter = new TempCenter();
        tempCenter.test();

        DictPage dictPage = new DictPage();
        dictPage.test();

        JobrolePage jobrolePage = new JobrolePage();
        jobrolePage.test();

        SettionPage settionPage = new SettionPage();
        settionPage.test();

        driver.quit();
    }
}