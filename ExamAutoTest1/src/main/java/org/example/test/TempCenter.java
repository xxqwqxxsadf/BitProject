package org.example.test;

import org.example.comment.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.text.SimpleDateFormat;
import java.util.Objects;

public class TempCenter extends Utils {

    public static WebElement searchBox;
    public static WebElement searchButton;
    public static WebElement publicRepo;
    public static WebElement privateRepo;
    public static WebElement addExample;

    public TempCenter() {
        super(templateCenter);
    }

    public void checkPage() throws InterruptedException {
        Thread.sleep(500);
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[1]/div/span")).getText(), "模板广场");
        searchBox = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[2]/div/div/div/div/div/span/span/input"));
        searchButton = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[2]/div/div/div/div/div/span/span/span/button/span"));
//        assert Objects.equals(searchBox.getText(), "搜模板"):searchBox.getText();

        publicRepo = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[3]/div/div[1]/div[1]/div/div[1]"));
        privateRepo = Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-tab-private\"]"));

        addExample = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[1]/span/div/div/button"));
    }

    public void createPrivateExample() throws InterruptedException {
        addExample.click();
        SimpleDateFormat s = new SimpleDateFormat("yyyy-MM-dd");
        String time = s.format(System.currentTimeMillis());
        String name = "自动化测试模板"+time;
        //*[@id="rc-tabs-1-panel-1"]/div/div/dl[2]/div
        //*[@id="rc-tabs-2-panel-1"]/div/div/dl[2]/div
        //*[@id="rc-tabs-1-panel-1"]/div/div/dl[2]/div
        int count = Utils.findElements(By.xpath("//*[@id=\"rc-tabs-1-panel-1\"]/div/div/dl[2]/div/div")).size();
        Thread.sleep(200);
        for(int i = 1 ; i <= count ; i++){
            Utils.findElement(By.xpath("//*[@id=\"rc-tabs-1-panel-1\"]/div/div/dl[2]/div/div["+i+"]")).click();
        }
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div/div/div[2]/div[1]/div[2]/div/button[5]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div/div[3]/div/div/div/div/div[4]/div/div[2]/div/div[2]/div[3]/button[2]")));
        Thread.sleep(200);
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div/div/div[4]/div/div[2]/div/div[2]/div[3]/button[2]")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"name_help\"]/div")));
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"name_help\"]/div")).getText(),"名称不能为空");
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"category_help\"]/div")).getText(),"请选择分类");
        Utils.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys(name);
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"category_help\"]/div")).getText(),"请选择分类");
        Utils.findElement(By.xpath("//*[@id=\"category\"]")).sendKeys("测试");
//        Utils.findElement(By.xpath("/html/body/div[5]/div/div/div/div[2]/div/div/div/div[3]")).click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div/div/div[4]/div/div[2]/div/div[2]/div[3]/button[2]")).click();
        Thread.sleep(5000);
        //*[@id="editor"]/div[2]/div[1]/div[2]/div/button[1]
        Utils.findElement(By.xpath("//*[@id=\"editor\"]/div[2]/div[1]/div[2]/div/button[1]")).click();
        Utils.findElement(By.xpath("//*[@id=\"rc-tabs-0-tab-private\"]")).click();
        //添加的模板名称是按照名称的英文进行排序的，不是创建的时间进行排序
/*        int c1 = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div/div/div/div")).size();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div/div/div/div[" + c1 + "]/div/div/div/div[2]/div[1]/div/div[1]/a")).getText(), name);*/

    }

    public void createPublicExample() throws InterruptedException {
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[1]/div[1]/span/div/div/button")).click();
        SimpleDateFormat s = new SimpleDateFormat("yyyy-MM-dd");
        String time = s.format(System.currentTimeMillis());
        String name = "自动化测试模板"+time;

        int count = Utils.findElements(By.xpath("//*[@id=\"rc-tabs-1-panel-1\"]/div/div/dl[2]/div/div")).size();
        Thread.sleep(200);
        for(int i = 1 ; i <= count ; i++){
            Utils.findElement(By.xpath("//*[@id=\"rc-tabs-1-panel-1\"]/div/div/dl[2]/div/div["+i+"]")).click();
        }
        Utils.findElement(By.xpath("//*[@id=\"editor\"]/div[2]/div[1]/div[2]/div/button[5]")).click();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"name_help\"]/div")).getText(),"名称不能为空");
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"category_help\"]/div")).getText(),"请选择分类");
        Utils.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys(name);
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"category_help\"]/div")).getText(),"请选择分类");
        Utils.findElement(By.xpath("//*[@id=\"category\"]")).sendKeys("测试");
        Utils.findElement(By.xpath("/html/body/div[5]/div/div/div/div[2]/div/div/div/div[3]")).click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div/div/div[4]/div/div[2]/div/div[2]/div[3]/button[2]")).click();
        Thread.sleep(5000);
        //*[@id="editor"]/div[2]/div[1]/div[2]/div/button[1]
        Utils.findElement(By.xpath("//*[@id=\"editor\"]/div[2]/div[1]/div[2]/div/button[1]")).click();
    }

    public void test() throws InterruptedException {
        checkPage();
        createPrivateExample();
//        createPublicExample();
    }


}
