package org.example.test;

import org.example.comment.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.text.SimpleDateFormat;
import java.util.Objects;

public class DictPage extends Utils {
    public DictPage() {
        super(customsettings);
    }

    public static WebElement createNew;
    public static WebElement find;
    public static WebElement reset;
    public static WebElement searchBox;
    public static int size;

    public static WebElement dictName;
    public static WebElement dictType;
    public static WebElement dictEncoding;
    public static WebElement dictMessage;
    public static WebElement confirm;

    private String name;

    public void checkPage(){
        createNew = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[2]/div[1]/div/div"));
        searchBox = Utils.findElement(By.xpath("//*[@id=\"name\"]"));
        find = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[1]/form/div/div[2]/div/div/div[2]/div/div/div/div/div/div[2]/button"));
        reset = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[1]/form/div/div[2]/div/div/div[2]/div/div/div/div/div/div[1]/button"));
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[1]/div")).getText(), "字典列表");
        new Actions(driver).sendKeys(Keys.END).perform();   //向下滚动
        String number = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*?(\\d+)\\s*条$", "$1");
        size = Integer.parseInt(number);
    }

    public void checkListTest(int a,int b,int size) throws InterruptedException {
        Thread.sleep(1000);
        //代码解释：下面两个条件中至少是一个为真。
//        assert size >= 10 || Utils.findElements(By.("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size() == size + 1;
        new Actions(driver).sendKeys(Keys.END).sendKeys(Keys.ESCAPE).perform();   //向下滚动
        int count = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li")).size();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li["+count+"]")).click();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li["+ count +"]/div/div[2]/div/div/div/div[2]/div/div/div/div["+ a +"]")).click();
//        new Actions(driver).sendKeys(Keys.END).perform();   //向下滚动
        Thread.sleep(200);
/*        if(size <= b){

            assert Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size() == size+1;
        }else{

            assert Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size() == b+1;
        }*/
    }

    public void listTest() throws InterruptedException {
//        checkListTest(1,10,size);
        checkListTest(2,20,size);
        checkListTest(3,50,size);
        checkListTest(4,100,size);
        checkListTest(1,10,size);
    }

    public void checkCreateElements(){
        dictName = findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[1]/div/div/div[2]/div/div/span/input"));
        dictEncoding = findElement(By.xpath("//*[@id=\"code\"]"));
        dictMessage = findElement(By.xpath("//*[@id=\"remark\"]"));
        dictType = findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[2]/div/div/div[2]/div/div/div/div[1]/span[1]"));
        confirm = findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[2]/button"));
//        /html/body/div[5]/div/div[3]/div/div/div[3]/div/div/div[2]
    }

    //字典名称，字典类型，字典编码中是必填的。
    public void createFail() throws InterruptedException {
//        new Actions(driver).sendKeys(Keys.HOME).perform();
        driver.navigate().refresh();
        Utils.findElement(By.xpath("/html/body/div[1]/div/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[2]/div[1]")).click();
        checkCreateElements();
//        assert Objects.equals(Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[1]/div/div")).getText(), "新增字典");
        wait.until(ExpectedConditions.elementToBeClickable(confirm));
        confirm.click();
        Thread.sleep(200);
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"name_help\"]/div")).getText(),"字典名称不能为空");
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"dictType_help\"]/div")).getText(),"字典类型不能为空");
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"code_help\"]/div")).getText(),"字典编码不能为空");

        dictName.sendKeys("第一个测试字典");
        confirm.click();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"dictType_help\"]/div")).getText(),"字典类型不能为空");
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"code_help\"]/div")).getText(),"字典编码不能为空");

        dictType.click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[2]/div/div[1]/div[2]/div[1]/div/div/div[2]/div/div/div/div[2]")).click();
        confirm.click();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"code_help\"]/div")).getText(),"字典编码不能为空");

        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[1]")).click();
    }

    public void createSuccess() throws InterruptedException {
//        new Actions(driver).sendKeys(Keys.HOME).perform();
        Utils.findElement(By.xpath("/html/body/div[1]/div/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[2]/div[1]")).click();
        checkCreateElements();
        assert Objects.equals(Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[1]/div/div")).getText(), "新增字典");
        SimpleDateFormat s1 = new SimpleDateFormat("yyyy-MM-dd");
        String time1 = s1.format(System.currentTimeMillis());

        name = "测试用例添加的字典"+time1;
        dictName.sendKeys(name);
        dictType.click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[2]/div/div[1]/div[2]/div[1]/div/div/div[2]/div/div/div/div[2]")).click();
        dictEncoding.sendKeys("utf-8");
        dictMessage.sendKeys("自动化测试描述");
        confirm.click();
        Thread.sleep(200);
        //检查添加成功以后的列表
        String number = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*?(\\d+)\\s*条$", "$1");
//        assert Integer.parseInt(number) == size+1;
        size+=1;

        //可能添加的字典一页放不下，最后一个一定在最后一页的最后一行。
        int n1 = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li")).size();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li["+ (n1-2) +"]")).click();
        new Actions(driver).sendKeys(Keys.END).perform();
        int n2 = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size();
//        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr["+ n2 +"]/td[1]/span")).getText(), name);

        //直接添加搜索功能
        Utils.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys(name);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[1]/form/div/div[2]/div/div/div[2]/div/div/div/div/div/div[2]/button"))).click();
//        assert Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*?(\\d+)\\s*条$", "$1")) == 1;
        //重置功能
        Thread.sleep(100);
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[1]/form/div/div[2]/div/div/div[2]/div/div/div/div/div/div[1]/button")).click();

//        assert Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*?(\\d+)\\s*条$", "$1")) > 1;
    }

    public void addDictTest() throws InterruptedException {
        //对第一个字典进行操作。
        //添加字典项
        driver.navigate().refresh();
        Thread.sleep(200);
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[2]/td[6]/div/div[1]")).click();
//        assert Objects.equals(Utils.findElement(By.xpath("/html/body/div[6]/div/div[2]/div/div[2]/div/div/div/div/div[1]/div/div[1]/div")).getText(), "字典列表");
        WebElement e1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div/div/button")));
        Thread.sleep(200);
        e1.click();
//        assert Utils.findElements(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div/div/div[2]/div/div/div/div/div/table/tbody/tr")).size() == dictcount+1;
        Thread.sleep(500);
        int dictcount = Utils.findElements(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div/div/div[2]/div/div/div/div/div/table/tbody/tr")).size();
        WebElement save = Utils.findElement(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div/div/div[2]/div/div/div/div/div/table/tbody/tr["+ dictcount +"]/td[6]/div/div[1]"));
        save.click();
//        assert Objects.equals(Utils.findElement(By.xpath("/html/body/div[6]/div/div[2]/div/div[2]/div/div/div/div/div[2]/div/div/div/div/div/table/tbody/tr[" + dictcount + "]/td[1]/div/div[1]/div/div/div/div/span/input")).getAttribute("placeholder"), "请输入");
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div/div/div[2]/div/div/div/div/div/table/tbody/tr["+ dictcount +"]/td[1]/div/div[1]/div/div/div/div/span/input")).sendKeys("dictKey");
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div/div/div[2]/div/div/div/div/div/table/tbody/tr["+ dictcount +"]/td[2]/div/div[1]/div/div/div/div/span/input")).sendKeys("dictvalue");
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div/div/div[2]/div/div/div/div/div/table/tbody/tr["+ dictcount +"]/td[6]/div/div[1]")).click();
        //删除第一个
        Thread.sleep(200);
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div/div/div[2]/div/div/div/div/div/table/tbody/tr[1]/td[6]/div")).click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div/div/div[2]/div/div/div/div/div/table/tbody/tr[1]/td[6]/div/div[2]")).click();
//        assert Objects.equals(Utils.findElement(By.xpath("/html/body/div[7]/div/div/div/div[2]/div/div[1]/div")).getText(), "删除此行?");
        try{
            Utils.findElement1(By.xpath("/html/body/div[4]/div/div/div/div[2]/div/div[2]/button[2]")).click();
        } catch (Exception e) {
            Utils.findElement1(By.xpath("/html/body/div[5]/div/div/div/div[2]/div/div[2]/button[2]")).click();
        }
//        assert Utils.findElements(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/div/div/div/div/div[2]/div/div/div/div/div/table/tbody/tr")).size() == dictcount-1;
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[2]/div/div[2]/button/span/span")).click();
        //编辑操作
        driver.navigate().refresh();
        String s = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[2]/td[1]/span")).getText();
        String s2 = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[2]/td[2]")).getText();
        String s3 = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[2]/td[4]")).getText();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[2]/td[6]/div/div[2]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div/div/ul/li[1]")));
        Utils.findElement(By.xpath("/html/body/div[4]/div/div/ul/li[1]")).click();
//        assert Objects.equals(Utils.findElement(By.xpath("/html/body/div[7]/div/div[3]/div/div/div[1]/div/div")).getText(), "修改字典");
        ScreenShot();
        try{
            Utils.findElement1(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[3]/div/div/div[2]/button")).click();

        } catch (RuntimeException e) {
            Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[2]/button")).click();
        }
        //删除第二个吧
        driver.navigate().refresh();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[3]/td[6]/div/div[2]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div/div/ul/li[2]")));
        Utils.findElement(By.xpath("/html/body/div[4]/div/div/ul/li[2]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[5]/div/div[2]/div/div[2]/div/div/div[2]/button[2]"))).click();
//        assert Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*?(\\d+)\\s*条$", "$1")) == size-1;
    }

    public void test() throws InterruptedException {
        checkPage();
        listTest();
        createFail();
        createSuccess();
        addDictTest();
    }
}
