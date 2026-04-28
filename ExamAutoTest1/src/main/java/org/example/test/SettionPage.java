package org.example.test;

import org.example.comment.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Objects;
import java.util.Set;

public class SettionPage extends Utils {

    static WebElement bSettion;
    static WebElement sSettion;
    static WebElement aiSettion;

    WebElement name;
    WebElement phone;
    WebElement email;
    WebElement profile;
    WebElement submit;
    WebElement updateimg;

    public SettionPage() {
        super(mysettion);
    }

    public void checkPage(){
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div/div/div[2]/div[1]")).getText(), "基本设置");
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div/div/div[2]/div[2]/div[2]/div[1]"));

        name = Utils.findElement(By.xpath("//*[@id=\"name\"]"));
        phone = Utils.findElement(By.xpath("//*[@id=\"phone\"]"));
        email = Utils.findElement(By.xpath("//*[@id=\"email\"]"));
        profile = Utils.findElement(By.xpath("//*[@id=\"profile\"]"));

        submit = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div/div/div[2]/div[2]/div[1]/form/div[5]/div[2]"));
        updateimg = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div/div/div[2]/div[2]/div[2]/span/div/span/div/button"));

        bSettion = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div/div/div[1]/ul/li[1]"));
        sSettion = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div/div/div[1]/ul/li[2]"));
        aiSettion = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div/div/div[1]/ul/li[3]"));
    }

    //修改个人信息
    public void updateSettion(){
        //先查看修改前的个人信息
        ScreenShot();

        new Actions(driver).doubleClick(name).sendKeys(Keys.DELETE).perform();
        submit.click();
//        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"name_help\"]/div")).getText(), "请输入您的昵称!");

        name.sendKeys("xxx");
        new Actions(driver).doubleClick(phone).sendKeys(Keys.DELETE).perform();
        submit.click();
//        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"phone_help\"]/div")).getText(),"请输入您的联系电话!");

        phone.sendKeys("1111111");
        new Actions(driver).doubleClick(email).sendKeys(Keys.DELETE).perform();
        submit.click();
//        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"email_help\"]/div")).getText(),"请输入您的邮箱!");

        email.sendKeys("222222");
        new Actions(driver).moveToElement(profile).click().click().click().sendKeys(Keys.DELETE).perform();
        submit.click();
//        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"profile_help\"]/div")).getText(),"请输入个人简介!");

        profile.sendKeys("hello world");
        submit.click();

        //查看修改后的数据
        ScreenShot();
    }

    /*    账号：55667788
    密码：11223344
    修改后的账号密码：44332211
    此功能无法实现，只进行check操作*/
    public void checkSettion1() throws InterruptedException {
        sSettion.click();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div/div/div[2]/div[1]")).getText(),"安全设置");
        WebElement updatepassword = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div/div/div[2]/div[2]/div/div/ul/li/ul/li/a"));
//        assert Objects.equals(updatepassword.getText(), "修改");
        updatepassword.click();
        try{
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[5]/div/div[2]/div/div[2]/div[3]/div/div/div[2]/button")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            Thread.sleep(500);
            assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"oldPassword_help\"]/div")).getText(), "请输入密码！");
            assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"password_help\"]/div")).getText(), "请输入密码！");
            assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"confirmPassword_help\"]/div")).getText(), "请再次输入密码");
            Utils.findElement(By.xpath("/html/body/div[5]/div/div[2]/div/div[2]/div[3]/div/div/div[1]/button")).click();
        }catch (Exception e){
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div[3]/div/div/div[2]/button")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            Thread.sleep(500);
            assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"oldPassword_help\"]/div")).getText(), "请输入密码！");
            assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"password_help\"]/div")).getText(), "请输入密码！");
            assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"confirmPassword_help\"]/div")).getText(), "请再次输入密码");
            Utils.findElement(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div[3]/div/div/div[1]/button")).click();
        }

    }


    public void checkSettion2(){
        aiSettion.click();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div/div/div[2]/div[1]")).getText(),"AI设置");
        driver.getWindowHandle();
        Utils.findElement(By.xpath("//*[@id=\"aiSetting_enabled\"]")).click();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div/div/div[2]/div[2]/div/form/div[2]/div/div[1]"));
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div/div/div[2]/div[2]/div/form/div[3]/div/div[1]"));
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div/div/div[2]/div[2]/div/form/div[4]/div/div[1]/label"));
        Utils.findElement(By.xpath("//*[@id=\"aiSetting_enabled_extra\"]/a")).click();
        Set<String> set = driver.getWindowHandles();
        assert set.size() == 3;
    }


    public void test() throws InterruptedException {
        checkPage();
        updateSettion();
        checkSettion1();
        checkSettion2();
    }

}
