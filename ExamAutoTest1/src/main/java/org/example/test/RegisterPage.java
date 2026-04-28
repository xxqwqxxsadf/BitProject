package org.example.test;

import org.example.comment.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.Objects;

import static org.example.constant.Constants.LOGINURL;

public class RegisterPage extends Utils {
    public static WebElement username;
    public static WebElement password;
    public static WebElement confirmPassword;
    public static WebElement userAccount;
    public static WebElement submit;
    public static WebElement returnLogPage;

    public RegisterPage() {
        super(registerpage);
    }

    public void RightPage(){
        username = Utils.findElement(By.xpath("//*[@id=\"name\"]"));
        password = Utils.findElement(By.xpath("//*[@id=\"password\"]"));
        userAccount = Utils.findElement(By.xpath("//*[@id=\"username\"]"));
        confirmPassword = Utils.findElement(By.xpath("//*[@id=\"rePassword\"]"));
        submit = Utils.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/form/button"));
        returnLogPage = Utils.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/form/div[5]/a"));
    }

    public void RegisterFail(){
        //密码确认为空
        username.sendKeys("xxx");
        password.sendKeys("11223344");
        userAccount.sendKeys("55667788");
        submit.click();
        Utils.findElement(By.xpath("//*[@id=\"rePassword_help\"]/div"));

        //姓名为空
        confirmPassword.sendKeys("11223344");
        new Actions(driver).doubleClick(username).sendKeys(Keys.DELETE).perform();
        submit.click();
        Utils.findElement(By.xpath("//*[@id=\"name_help\"]/div"));

        //登陆账号为空
        username.sendKeys("xxx");
        new Actions(driver).doubleClick(userAccount).sendKeys(Keys.DELETE).perform();
        submit.click();
        Utils.findElement(By.xpath("//*[@id=\"username_help\"]/div"));

        //密码为空
        userAccount.sendKeys("55667788");
        new Actions(driver).doubleClick(password).sendKeys(Keys.DELETE).perform();
        submit.click();
        Utils.findElement(By.xpath("//*[@id=\"password_help\"]/div"));

        //密码输入少于6位
        password.sendKeys("1122");
        submit.click();
        Utils.findElement(By.xpath("//*[@id=\"password_help\"]/div"));

        //两次密码输入不一致
        password.sendKeys("33445566");
        submit.click();
        Utils.findElement(By.xpath("//*[@id=\"password_help\"]/div"));

        //TODO输入的账号是已经存在的

    }

    public void RegisterSuccess(){
        new Actions(driver).doubleClick(username).sendKeys(Keys.DELETE).sendKeys("xxx").perform();
        new Actions(driver).doubleClick(password).sendKeys(Keys.DELETE).sendKeys("11223344").perform();
        new Actions(driver).doubleClick(userAccount).sendKeys(Keys.DELETE).sendKeys("5667788").perform();
        new Actions(driver).doubleClick(confirmPassword).sendKeys(Keys.DELETE).sendKeys("5667788").perform();
        submit.click();

        assert Objects.equals(driver.getCurrentUrl(),LOGINURL);
    }

    public void ReturnButton(){
        returnLogPage.click();
        assert Objects.equals(driver.getCurrentUrl(), "http://49.235.61.184:8080/user/login");
    }

    public void test(){
        RightPage();
        RegisterFail();
        ReturnButton();
        //注册成功
//        driver.get(registerUrl);
//        RegisterSuccess();
    }
}
