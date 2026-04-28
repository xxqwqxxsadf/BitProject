package org.example.test;

import org.example.comment.Utils;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

import static org.example.comment.Utils.createDriver;

public class BeforeLogin extends Utils {
    public BeforeLogin() {
        super(loginpage);
    }

    public void noLogin(String url){
        driver.get(url);
        System.out.println(driver.getCurrentUrl());
        System.out.println(loginpage);

    }

    public void test() throws InterruptedException {
        noLogin(homepage);
        noLogin(projectpage);
        noLogin(exercisepage);
        noLogin(MyBankpage);
        noLogin(issummessagepage);
        noLogin(mynotepage);
        noLogin(templateCenter);
        noLogin(organization);
        noLogin(jobroles);
        noLogin(customsettings);
        noLogin(mynotepage);

        LoginPage loginPage = new LoginPage();
        loginPage.checkPageRight();
        loginPage.loginSuccess();
    }
}
