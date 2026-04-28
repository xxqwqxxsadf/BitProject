package org.example.test;

import org.example.comment.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.Objects;
import java.util.Set;

import static org.example.constant.Constants.USERNAME;

public class HomePage extends Utils {

    public static WebElement myExams;
    public static WebElement myTest;
    public static WebElement testRecord;
    public static WebElement examRecord;

    public HomePage() {
        super(homepage);
    }

    public void checkPageRight() throws InterruptedException {
        driver.get(homepage);
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[1]/div/span"));
        Thread.sleep(100);
        String text = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[2]/div/div/div/div/div/div[2]/div[1]")).getText();
        assert text.matches(".*"+USERNAME+"，.*祝你开心每一天！"):text;

        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[2]"));
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[1]/div/div"));
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div"));
        myExams = Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-tab-exam\"]"));
        myTest = Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-tab-survey\"]"));
        testRecord = Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-tab-surveyHistory\"]"));
        examRecord = Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-tab-examHistory\"]"));

        myExams.click();
        Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-panel-exam\"]/div/div/div/div[2]/div/div/div/div/div/table/thead/tr/th[1]"));
        Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-panel-exam\"]/div/div/div/div[2]/div/div/div/div/div/table/thead/tr/th[2]"));

        myTest.click();
        Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-panel-survey\"]/div/div/div/div[2]/div/div/div/div/div/table/thead/tr/th[1]"));
        Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-panel-survey\"]/div/div/div/div[2]/div/div/div/div/div/table/thead/tr/th[2]"));

        testRecord.click();
        Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-panel-surveyHistory\"]/div/div/div/div[2]/div/div/div/div/div/table/thead/tr/th[1]"));
        Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-panel-surveyHistory\"]/div/div/div/div[2]/div/div/div/div/div/table/thead/tr/th[2]"));

        examRecord.click();
        Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-panel-examHistory\"]/div/div/div/div[2]/div/div/div/div/div/table/thead/tr/th[1]"));
        Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-panel-examHistory\"]/div/div/div/div[2]/div/div/div/div/div/table/thead/tr/th[2]"));

        ScreenShot();
    }

}
