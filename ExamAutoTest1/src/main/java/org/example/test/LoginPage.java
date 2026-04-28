package org.example.test;

import org.example.comment.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.sql.Time;

public class LoginPage extends Utils {

    public static WebElement username;
    public static WebElement password;
    public static WebElement submit;
    public static WebElement register;

    public LoginPage() {  //因为父类没有无参构造方法，所以需要重写构造方法。此处是重载，也可以重载
        super(loginpage);
    }

    public void checkPageRight(){
        driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[1]/div[1]/span"));
        driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[1]/div[1]/img"));
        driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[1]/div[2]"));
        driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/form/div[3]/a"));
        register =driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/form/div[3]/a"));
        username = driver.findElement(By.xpath("//*[@id=\"username\"]"));
        password = driver.findElement(By.xpath("//*[@id=\"password\"]"));
        submit = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/form/button"));
    }

    public void registerPage(){
        register.click();
        registerpage = driver.getCurrentUrl();
//        try{
//            register.click();
//            registerpage = driver.getCurrentUrl();
//            RegisterPage r = new RegisterPage();
//            r.test();
//        }catch(Exception e){
//            System.out.println("注册页面发生异常");
//            throw new RuntimeException(e);
//        }
        ScreenShot();
    }

/*    账号：55667788
    密码：11223344*/
    public void loginFail() throws InterruptedException {
        //都为空
        System.out.println(submit.getText());
        submit.click();
        Utils.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/form/div[1]/div/div"));
        Utils.findElement(By.xpath("//*[@id=\"username_help\"]/div"));
        Utils.findElement(By.xpath("//*[@id=\"password_help\"]/div"));

        //密码为空
        username.sendKeys("55667788");
        submit.click();
        Utils.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/form/div[1]/div/div"));
        Utils.findElement(By.xpath("//*[@id=\"password_help\"]/div"));

        //账号为空
        Utils.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/form/div[1]/div/div/div/div/span/span[2]")).click();
        password.sendKeys("11223344");
        submit.click();
        Utils.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/form/div[1]/div/div"));

        //账号错误
        username.sendKeys("5566778");
        submit.click();
        Utils.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/form/div[1]/div/div"));

        //密码错误
        username.sendKeys("8");
        password.sendKeys("11");
        submit.click();
        Utils.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/form/div[1]/div/div"));

        //账号密码都错误
        username.sendKeys("8");
        submit.click();
        Utils.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div/form/div[1]/div/div"));
        ScreenShot();
    }

    public void loginSuccess() throws InterruptedException {
        new Actions(driver).doubleClick(username).click(username).sendKeys(Keys.DELETE).sendKeys("55667788").perform();
        new Actions(driver).doubleClick(password).sendKeys(Keys.DELETE).sendKeys("11223344").perform();
        Thread.sleep(300);
        submit.click();
        try{
            Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[1]"));
        }catch(Exception e){
            System.out.println("登录失败");
            throw new RuntimeException(e);
        }
        homepage = driver.getCurrentUrl();
        ScreenShot();
    }

    public void test() throws InterruptedException {
        checkPageRight();
        registerPage();
        checkPageRight();
        loginFail();
        loginSuccess();
    }
}
