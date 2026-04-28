package org.example.test;

import org.example.comment.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.Objects;

public class Project extends Utils {

    public static WebElement element1;
    public static WebElement element2;
    public static WebElement newElement;
    public static WebElement findLine;
    public static WebElement findButton;

    public Project() {
        super(projectpage);
    }

    public void checkPageRight(){
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[1]/div/span"));
        element1 = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[2]/div/div/div/div/div/div/div/div/label[1]"));
        element2 = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[2]/div/div/div/div/div/div/div/div/label[2]"));
        newElement = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[1]/span/div/div/button"));

        findLine = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[2]/div/div/div/div/div/div/div/span/span/input"));
        findButton = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[2]/div/div/div/div/div/div/div/span/span/span/button/span"));
        findLine.sendKeys("搜索测试");
        ScreenShot();

        assert Objects.equals(newElement.getText(), "新建");

        ScreenShot();
    }

    //这里有bug，不做自动化测试
    public void creatProject(){
        driver.get(homepage);
        int n = Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[2]/div/div/div/div/div/div[3]/div[1]/div/div[2]/span/span")).getText());
        driver.get(projectpage);
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[1]/span/div/div")).click();
        Utils.findElement(By.xpath("/html/body/div[7]/div/div/ul/li[1]")).click();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"editorContent\"]/div/div/div[1]/div[2]/div[1]/div/pre/div[1]/p")).getText(),"请输入标题");
        Utils.findElement(By.xpath("//*[@id=\"rc-tabs-9-panel-1\"]/div/div/dl[1]/div/div[1]/dd/div")).click();
        Utils.findElement(By.xpath("//*[@id=\"editor\"]/div[2]/div[1]/div[2]/div/button[4]")).click();
        Utils.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div[1]/div[6]/a/button")).click();
        driver.get(homepage);
        assert Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[2]/div/div/div/div/div/div[3]/div[1]/div/div[2]/span/span")).getText()) == n+1;
    }

    public void test(){
        checkPageRight();
//        creatProject();
    }
}
