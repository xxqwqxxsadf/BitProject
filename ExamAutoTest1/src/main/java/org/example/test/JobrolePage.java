package org.example.test;

import org.example.comment.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.text.SimpleDateFormat;
import java.util.Objects;

public class JobrolePage extends Utils {
    public JobrolePage() {
        super(jobroles);
    }

    int size;

    public void checkPage(){
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[1]/div")).getText(),"岗位列表");
        //TODO 添加其他页面元素检查
        ScreenShot();
    }

    //岗位名称和岗位编码是一定要填写的,这里没有编写新建错误测试用例
    public void createNew() throws InterruptedException {
        size = Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*总共\\s*(\\d+).*", "$1"));
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[2]/div[1]/div/div/button")).click();
//        assert Objects.equals(Utils.findElement(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[1]/div/div")).getText(),"查看岗位");
        SimpleDateFormat s = new SimpleDateFormat("yyyy-MM-dd");
        String time = s.format(System.currentTimeMillis());
        String id = new SimpleDateFormat("HHmmss").format(System.currentTimeMillis());
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[1]/div/div/div[2]/div/div/span/input")).sendKeys("测试添加岗位"+time);
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[2]/div/div/div[2]/div/div/span/input")).sendKeys(id);
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[2]/button")).click();

//        assert Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*总共\\s*(\\d+).*", "$1")) == size+1;
        //搜索功能
        Utils.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys("测试添加岗位"+time);
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[1]/form/div/div[2]/div/div/div[2]/div/div/div/div/div/div[2]/button")).click();
//        assert 0<Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*总共\\s*(\\d+).*", "$1"));
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[1]/form/div/div[2]/div/div/div[2]/div/div/div/div/div/div[1]/button")).click();
        Thread.sleep(500);
//        assert Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*总共\\s*(\\d+).*", "$1")) == size;

        int n1 = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li")).size();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li["+ (n1-2) +"]")).click();
        Thread.sleep(500);
        int n2 = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size();
        if(n2 == 1){
            throw new RuntimeException("岗位列表出现错误");
        }
        //检查默认是全部
//        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[" + (n2 - 1) + "]/td[3]")).getText(), "全部");
        //对最后一个进行编辑操作
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr["+ n2 +"]/td[4]/div/div[1]")).click();
//        assert Objects.equals(Utils.findElement(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[1]/div/div")).getText(), "修改岗位");
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[2]/div/div/div/div/div[2]/div/div/div")).click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[2]/div/div/div/div/div[2]/div/div/div/div[2]/div/div/div/div[2]/div/div/div/div[1]")).click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[2]/button")).click();
//        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[" + n2 + "]/td[3]")).getText(), "本人");
        ScreenShot();
        //对最后一个进行删除操作
        Thread.sleep(500);
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr["+ n2 +"]/td[4]/div/div[2]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div[2]/button[2]"))).click();
    }

    public void test() throws InterruptedException {
        checkPage();
        createNew();
    }
}
