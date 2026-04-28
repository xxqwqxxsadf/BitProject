package org.example.test;

import org.example.comment.Utils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import javax.script.ScriptEngine;
import java.util.List;
import java.util.Objects;

public class ExercisePage extends Utils {

    public static WebElement statue;
    public static WebElement reset;
    public static WebElement find;
    public static WebElement ListSetting;
    public static int size;


    public ExercisePage() {
        super(exercisepage);
    }

    public void checkPageRight(){
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[1]/div[1]/div[1]/div"));
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[1]/form/div/div[1]/div/div/div[1]/label"));
        statue = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[1]/form/div/div[1]/div/div/div[2]/div"));
        size = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size();
        statue.click();
        ScreenShot();

        reset = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[1]/form/div/div[2]/div/div/div[2]/div/div/div/div/div/div[1]"));
        find = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[1]/form/div/div[2]/div/div/div[2]/div/div/div/div/div/div[2]"));
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[1]/div/div[1]"));
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[1]/div/div[2]"));
        ListSetting = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[1]/div/div[2]/div/div/div[3]"));
    }

    public void listSetting(){
        ListSetting.click();
        Utils.findElement(By.xpath("/html/body/div[5]/div/div/div/div[2]/div[2]/div/div/div[3]"));

        Utils.findElement(By.xpath("/html/body/div[5]/div/div/div/div[2]/div[1]/div/label")).click();
        ScreenShot();

        Utils.findElement(By.xpath("/html/body/div[5]/div/div/div/div[2]/div[2]/div/div/div[3]/div/div/div/div[1]")).click();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/thead/tr/th[1]")).getText(), "练习名称");

        Utils.findElement(By.xpath("/html/body/div[5]/div/div/div/div[2]/div[2]/div/div/div[3]/div/div/div/div[2]")).click();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/thead/tr/th[2]")).getText(), "练习进度");

        Utils.findElement(By.xpath("/html/body/div[5]/div/div/div/div[2]/div[2]/div/div/div[3]/div/div/div/div[3]")).click();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/thead/tr/th[3]")).getText(), "练习类型");

        Utils.findElement(By.xpath("/html/body/div[5]/div/div/div/div[2]/div[2]/div/div/div[3]/div/div/div/div[4]")).click();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/thead/tr/th[4]")).getText(), "状态");

        Utils.findElement(By.xpath("/html/body/div[5]/div/div/div/div[2]/div[2]/div/div/div[3]/div/div/div/div[5]")).click();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/thead/tr/th[5]")).getText(), "创建时间");

        Utils.findElement(By.xpath("/html/body/div[5]/div/div/div/div[2]/div[2]/div/div/div[3]/div/div/div/div[6]")).click();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/thead/tr/th[6]")).getText(), "操作");

        assert Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/thead/tr/th")).size() == 6;
        ScreenShot();

        Utils.findElement(By.xpath("/html/body/div[5]/div/div/div/div[2]/div[1]/div/label")).click();
        assert Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/thead/tr/th")).size() == 1;

        Utils.findElement(By.xpath("/html/body/div[5]/div/div/div/div[2]/div[1]/div/a")).click();
        assert Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/thead/tr/th")).size() == 6;
    }

    public void ExerciseTest() throws InterruptedException {
        WebElement e1 = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[1]/div[1]/div[1]/div"));
        WebElement e2 = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[1]/div[1]/div[1]/div/div[2]"));
        wait.until(ExpectedConditions.elementToBeClickable(e2));
        e2.click();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr/td[3]/div")).click();
        String title = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr/td[1]")).getText();

        Thread.sleep(500);
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div[2]/div[1]/div")).click();
        List<WebElement> elements = Utils.findElements(By.xpath("//*[@id=\"root\"]/div[2]/div/div/div[6]/div[2]"));
        ScreenShot();
        //一般情况下题库不为空
        if(elements.isEmpty()){
            Utils.findElement(By.xpath("//*[@id=\"root\"]/div[1]/nav/ol/li[1]/span[1]")).click();
            driver.get(exercisepage);
        }else{
            //直接点击最后一道题然后答题结束
            Utils.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div/div[6]/div[2]/div["+elements.size()+"]")).click();
            Utils.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div/div[5]/div[2]/div[2]/button")).click();
            assert Objects.equals(driver.getCurrentUrl(), exercisepage);
        }
        Thread.sleep(100);
//        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr["+ size +"]/td[1]")).getText(), title):title+size;
    }

    //对刚添加的最后一个进行删除
    public void deleteTest() throws InterruptedException {
        Thread.sleep(500);
        size = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr["+ size +"]/td[6]/div/div[3]")).click();
//        assert Objects.equals(Utils.findElement(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div[1]/span[2]")).getText(),"删除练习");
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", Utils.findElement(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div[2]/button[2]")));
        assert Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size() == size;
    }

    public void test() throws InterruptedException {
        checkPageRight();
        listSetting();
        ExerciseTest();
        deleteTest();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/aside/div/div[1]/ul/li[4]/div")).click();
    }

}
