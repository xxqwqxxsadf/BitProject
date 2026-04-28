package org.example.test;

import org.example.comment.Utils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.security.Key;
import java.util.Objects;
import java.util.Set;

public class PublicSpace extends Utils {
    public PublicSpace() {
        super(homepage);
    }

    public static WebElement version;

    public void getPage() throws InterruptedException {

        driver.manage().window().maximize();

        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/header[2]/div"));
        version = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/header[2]/div/div[3]/div/div/div/div[1]/span"));

        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[2]")).click();
        projectpage = driver.getCurrentUrl();

        findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[3]")).click();
        exercisepage = driver.getCurrentUrl();

        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[4]/div")).click();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[4]/ul/li[1]")).click();
        MyBankpage = driver.getCurrentUrl();

        findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[4]/ul/li[2]")).click();
        issummessagepage = driver.getCurrentUrl();

        findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[4]/ul/li[3]")).click();
        mynotepage = driver.getCurrentUrl();

        findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[5]")).click();
        templateCenter = driver.getCurrentUrl();

        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[6]/div")));
        Thread.sleep(100);
        element.click();
        findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[6]/ul/li[1]")).click();
        organization = driver.getCurrentUrl();

        findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[6]/ul/li[2]")).click();
        jobroles = driver.getCurrentUrl();

        findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[6]/ul/li[3]")).click();
        customsettings = driver.getCurrentUrl();

        findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[6]/ul/li[4]")).click();
        mysettion = driver.getCurrentUrl();

        driver.get(homepage);
    }

    public void refresh(){
        version = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/header[2]/div/div[3]/div/div/div/div[1]/span"));
    }

    //公共区域中的版本按键。
    public void checkVersion(){
        loginHandle = driver.getWindowHandle();
        version.click();
        Set<String> allWindows = driver.getWindowHandles();
//        assert allWindows.contains("https://surveyking.cn/faq");
//        System.out.println(driver.getCurrentUrl());
        assert allWindows.size() == 2;
        ScreenShot();
        driver.switchTo().window(loginHandle);
    }

    //*[@id="sk-layout"]/div/div/section/div[2]/header[2]/div/div[3]/div/div/div/div[2]/span
    public void styleSetting(){
        try{
            WebElement element1 = Utils.findElement1(By.cssSelector("body > div:nth-child(8) > div > div > ul > li:nth-child(1)"));
            if(element1.isDisplayed()){
                element1.click();
            }else{
                new Actions(driver).moveToElement(element1).click().perform();
            }
        }catch(TimeoutException e){
            Utils.findElement1(By.cssSelector("body > div:nth-child(7) > div > div > ul > li:nth-child(1)")).click();
        }
        ScreenShot();
        Utils.findElement1(By.xpath("//*[@id=\"sk-layout\"]/div[2]/div[3]/div/div/div")).sendKeys(Keys.ESCAPE);
    }

    public void themeSetting(){
        try{
            Utils.findElement1(By.cssSelector("body > div:nth-child(8) > div > div > ul > li:nth-child(2)")).click();
        }catch(Exception e){
            Utils.findElement1(By.cssSelector("body > div:nth-child(7) > div > div > ul > li:nth-child(2)")).click();
        }
        ScreenShot();
        assert Objects.equals(driver.getCurrentUrl(), mysettion);
    }

    public void outLogin() throws InterruptedException {
        try{
            Utils.findElement1(By.cssSelector("body > div:nth-child(8) > div > div > ul > li:nth-child(4)")).click();
        }catch(Exception e){
            Utils.findElement1(By.cssSelector("body > div:nth-child(7) > div > div > ul > li:nth-child(4)")).click();
        }
        System.out.println(driver.getCurrentUrl());
        Utils.findElement(By.xpath("/html/body/div[1]/div/div[2]/div[2]/div/form/button"));
        LoginPage loginPage = new LoginPage();
//        loginPage.loginSuccess();
    }

    //公共区域的设置按键
    public void setting() throws InterruptedException {
        findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/header[2]/div/div[3]/div/div/div/div[2]/span")).click();
        styleSetting();
        findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/header[2]/div/div[3]/div/div/div/div[2]/span")).click();
        themeSetting();
        findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/header[2]/div/div[3]/div/div/div/div[2]/span")).click();
        outLogin();
    }

    //公共区域
    public void test() throws InterruptedException {
        getPage();
        refresh();
        checkVersion();
        refresh();
        setting();
    }
}
