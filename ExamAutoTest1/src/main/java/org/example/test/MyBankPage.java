package org.example.test;

import org.example.comment.Utils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;


import java.text.SimpleDateFormat;
import java.util.Objects;

public class MyBankPage extends Utils {

    public static WebElement newBuild;

    public MyBankPage() {
        super(MyBankpage);
    }

    public void checkPage(){
        newBuild = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[2]/div[1]/div/div/button"));
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[1]/div")).getText(), "题库列表");
    }

    //题库名称和题库类型是必填项
    public void newTestFail() throws InterruptedException {
        newBuild.click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[1]/div/div"));
        //都不填                                   /html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[2]/button
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[2]/button"))).click();
        Thread.sleep(100);
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"name_help\"]/div")).getText(),"题库名称不能为空");
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"mode_help\"]/div")).getText(),"请选择题库类型");
        //只填写一个名称
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[1]/div/div/div[2]/div/div/span/input")).sendKeys("第一个测试题库");
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[2]/button")).click();
        Thread.sleep(100);
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"mode_help\"]/div")).getText(),"请选择题库类型");

        new Actions(driver).doubleClick(Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[1]/div/div/div[2]/div/div/span/input"))).click().sendKeys(Keys.DELETE).perform();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[4]/div/div[1]/div[2]/div[1]"))).click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[4]/div/div[1]/div[2]/div[1]/div/div/div[2]/div/div/div/div[2]/div/div/div/div[1]")).click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[2]/button")).click();
        Thread.sleep(100);
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"name_help\"]/div")).getText(),"题库名称不能为空");
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[1]/button")).click();
    }

    //添加测试用例
    public void newTestSuccess() throws InterruptedException {

        ScreenShot();

        new Actions(driver).scrollByAmount(0, 300).perform();   //向下滚动
        String text = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText();
        String lastNumber = text.replaceAll(".*?(\\d+)\\s*条$", "$1");
//        int number = Integer.parseInt(lastNumber);

        newBuild.click();
//        assert Objects.equals(Utils.findElement(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[1]/div/div")).getText(),"新增题库");
        SimpleDateFormat s = new SimpleDateFormat("yyyy-MM-dd");
        String time = s.format(System.currentTimeMillis());

//        driver.get(exercisepage);

 /*       for (WebElement e : Utils.findElements(By.xpath("您的XPath"))) {
            if (Objects.equals(e.getAttribute("data-node-key"), "问卷")) {
                System.out.println("找到元素，准备点击");

                // 1. 添加调试
                System.out.println("元素信息: 显示=" + e.isDisplayed() +
                        ", 启用=" + e.isEnabled() +
                        ", 文本=" + e.getText());

                // 2. 等待一下
                Thread.sleep(1000);

                // 3. 滚动到元素可见
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView({block: 'center'});", e
                );

                // 4. 再次等待
                Thread.sleep(500);

                // 5. 高亮元素
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].style.border='3px solid red';", e
                );

                // 6. 点击
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", e);

                // 7. 验证
                Thread.sleep(1000);
                System.out.println("点击后URL: " + driver.getCurrentUrl());

                break;
            }
        }*/


/*        for(WebElement e:Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[1]/div[1]/div[1]/div/div"))){
            if(Objects.equals(e.getAttribute("data-node-key"), "问卷")){
//                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", e);
                wait.until(ExpectedConditions.elementToBeClickable(e)).click();
                break;
            }
        }
        int c2 = Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*总共\\s*(\\d+).*", "$1"));

        for(WebElement e:Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[1]/div[1]/div[1]/div/div"))){
            if(Objects.equals(e.getAttribute("data-node-key"), "测试题库")){
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", e);
*//*                Thread.sleep(500);
                e.click();*//*
                break;
            }
        }
        int c1 = Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*总共\\s*(\\d+).*", "$1"));*/

//        driver.get("http://49.235.61.184:8080/repo/index");

        //添加第一个题库
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[1]/div/div/div[2]/div/div/span/input")).sendKeys("问卷题库"+time);
        Utils.findElement(By.xpath("//*[@id=\"category\"]")).sendKeys("问卷");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[4]/div/div[1]/div[2]/div[1]"))).click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[4]/div/div[1]/div[2]/div[1]/div/div/div[2]/div/div/div/div[2]/div/div/div/div[1]")).click();
        Utils.findElement(By.xpath("//*[@id=\"description\"]")).sendKeys("这是一个新建的测试");
        //确定按钮
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[2]/button")).click();
        //点击刷新按钮
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[2]/div[2]/div/div[1]")).click();
//        assert Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*?(\\d+)\\s*条$", "$1")) == number+1;
//        number+=1;

        int page = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li")).size();
        WebElement e2 = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[" + (page - 2) + "]"));
        Thread.sleep(500);
        e2.click();
        ScreenShot();
/*        Thread.sleep(100);
        int count = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size();
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr["+ count +"]/td[4]/span")).getText(), "问卷"):count;*/

        //添加第二个题库
        driver.navigate().refresh();
        Thread.sleep(200);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[2]/div[1]/div/div/button"))).click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[1]/div/div/div[2]/div/div/span/input")).sendKeys("测试题库"+time);
        Utils.findElement(By.xpath("//*[@id=\"category\"]")).sendKeys("测试题库");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[4]/div/div[1]/div[2]/div[1]"))).click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[4]/div/div[1]/div[2]/div[1]/div/div/div[2]/div/div/div/div[2]/div/div/div/div[2]")).click();
        Utils.findElement(By.xpath("//*[@id=\"description\"]")).sendKeys("这是一个新建的测试");
        //确定按钮
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[2]/button")).click();
        //点击刷新按钮
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[2]/div[2]/div/div[1]")).click();
//        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[" + count + "]/td[9]/div/div[2]/a")).getAttribute("style"), "display: unset");
        page = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li")).size();
        WebElement e1 = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[" + (page - 2) + "]"));
        Thread.sleep(100);
        e1.click();
        ScreenShot();
//        count = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size();
//        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr["+ count +"]/td[4]/span")).getText(), "测试");

        //添加第三个题库,添加到练习题库
        driver.navigate().refresh();
        Thread.sleep(100);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[2]/div[1]/div/div/button"))).click();
        try{
            Utils.findElement1(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[2]/form/div[1]/div/div[1]/div/div/div[2]/div/div/span/input")).sendKeys("测试题库"+time);
        }catch(Exception e){
            Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[1]/div/div/div[2]/div/div/span/input")).sendKeys("测试题库"+time);
        }
        Utils.findElement(By.xpath("//*[@id=\"category\"]")).sendKeys("测试题库");
        try{
            Thread.sleep(200);
            Utils.findElement1(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[1]/div/div"));
            Utils.findElement(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[2]/form/div[1]/div/div[4]/div/div[1]/div[2]/div[1]")).click();
            Utils.findElement1(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[2]/form/div[1]/div/div[4]/div/div[1]/div[2]/div[1]/div/div/div[2]/div/div/div/div[2]/div/div/div/div[2]")).click();
        }catch(Exception e){
            Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[4]/div/div[1]/div[2]/div[1]")).click();
            Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[4]/div/div[1]/div[2]/div[1]/div/div/div[2]/div/div/div/div[2]/div/div/div/div[2]")).click();

        }
        Utils.findElement(By.xpath("//*[@id=\"shared\"]")).click();
        Utils.findElement(By.xpath("//*[@id=\"isPractice\"]")).click();
        Utils.findElement(By.xpath("//*[@id=\"description\"]")).sendKeys("这是一个新建的添加到练习题库的测试");
        //确定按钮
        try{
            Utils.findElement1(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[3]/div/div/div[2]/button")).click();
        }catch(Exception e){
            Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[2]/button")).click();

        }
        //点击刷新按钮
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[2]/div[2]/div/div[1]")).click();
/*        if(count == 12){
            Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li["+ Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li")).size() +"]")).click();
            count = 1;
        }
        count+=1;
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[" + count + "]/td[9]/div/div[2]/a")).getAttribute("style"), "display: unset");
        for(WebElement e:Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[1]/div[1]/div[1]/div/div"))){
            if(Objects.equals(e.getAttribute("data-node-key"), "测试题库")){
                e.click();
                break;
            }
        }*/

//        assert Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*总共\\s*(\\d+).*", "$1")) == c1+1;
/*        //添加第四个题库
        driver.navigate().refresh();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[2]/div[1]/div/div/button"))).click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[1]/div/div/div[2]/div/div/span/input")).sendKeys("测试题库"+time);
        Utils.findElement(By.xpath("//*[@id=\"category\"]")).sendKeys("测试题库");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[4]/div/div[1]/div[2]/div[1]"))).click();
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/form/div[1]/div/div[4]/div/div[1]/div[2]/div[1]/div/div/div[2]/div/div/div/div[2]/div/div/div/div[2]")).click();
        Utils.findElement(By.xpath("//*[@id=\"isPractice\"]")).click();
        Utils.findElement(By.xpath("//*[@id=\"description\"]")).sendKeys("这是一个新建的添加到练习题库的测试");
        //确定按钮
        Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[3]/div/div/div[2]/button")).click();
        //点击刷新按钮
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[1]/div/div[2]/div[2]/div/div[1]")).click();*/
/*        if(count == 12){
            Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li["+ Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li")).size() +"]")).click();
            count = 1;
        }
        count+=1;
        assert Objects.equals(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[" + count + "]/td[9]/div/div[2]/a")).getAttribute("style"), "display: unset");
        for(WebElement e:Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[1]/div[1]/div[1]/div/div"))){
            if(Objects.equals(e.getAttribute("data-node-key"), "测试题库")){
                e.click();
                break;
            }
        }*/
//        assert Integer.parseInt(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div[2]/div[2]/div/div[2]/div/div/ul/li[1]")).getText().replaceAll(".*总共\\s*(\\d+).*", "$1")) == c2+1;
    }

    //为最后一个题库添加题目，添加两个题目
    public void createProblem() throws InterruptedException {
        driver.navigate().refresh();
        Thread.sleep(500);
        int page = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li")).size();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li["+ (page-2) +"]")).click();
        Thread.sleep(500);
        int size = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr["+ size +"]/td[9]/div/div[1]")).click();
//        assert Objects.equals(Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[1]/div[1]/div/span")).getText(), "添加试题");
//        String message = "感谢您能抽出几分钟时间来参加本次答题，现在我们就马上开始吧！【欢迎语】\n" +
//                "1+1=？（10分）【单选题】\n" +
//                "1\n" +
//                "2（正确答案）\n" +
//                "答案解析：太简单了\n" +
//                "标签：简单\n" +
//                "\n" +
//                "1+1=3（10分）【判断题】\n" +
//                "正确\n" +
//                "错误（正确答案）";
//        WebElement element = driver.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[2]/div[2]/div[1]/div/div/div[6]/div[1]/div/div/div/div[5]/pre"));
//        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
//        wait.until(ExpectedConditions.elementToBeClickable(element)).sendKeys(message);
//        String editorXPath = "/html/body/div[4]/div/div[3]/div/div/div[2]/div[2]/div[1]/div/div/div[6]";
//        WebElement editElement = Utils.findElement(By.xpath(editorXPath));
/*        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];",
                editElement, message
        );*/
//        ((JavascriptExecutor) driver).executeScript("arguments[0].textContent = arguments[1];", editElement, message);
        ScreenShot();
        try{
            Utils.findElement1(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[1]/div[2]/div/div[1]/button")).click();
        }catch (Exception e){
            Utils.findElement(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[1]/div[2]/div/div[1]/button")).click();
        }
    }
    public void manage() throws InterruptedException {
        int size = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr["+ size +"]/td[9]/div/div[3]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[1]/div[1]/div")));
        assert Objects.equals(Utils.findElement(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[1]/div[1]/div")).getText(), "试题管理");
/*        String text = Utils.findElement(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[2]/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText();
        String lastNumber = text.replaceAll(".*?(\\d+)\\s*条$", "$1");
        assert Integer.parseInt(lastNumber) == 2;*/
        Thread.sleep(200);
        try{
            Utils.findElement(By.xpath("/html/body/div[5]/div/div[3]/div/div/div[1]/div[2]/div/div/button")).click();
        }catch (Exception e){
            Utils.findElement(By.xpath("/html/body/div[4]/div/div[3]/div/div/div[1]/div[2]/div/div/button")).click();
        }
    }

    //删除第2个题库
    public void deleteFirstTest() throws InterruptedException {
        driver.navigate().refresh();
//        int page = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li")).size();
//        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li["+ (page-2) +"]")).click();
        Thread.sleep(200);
        int count = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size();

        //点击更多（三个点）
//        int c1 = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[2]/td[9]/div/div")).size();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[3]/td[9]/div/div[4]")).click();
        //点击删除按钮
        Utils.findElement(By.xpath("/html/body/div[4]/div/div/ul/li[3]/span")).click();
        WebElement c1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[5]/div/div[2]/div/div[2]/div/div/div[2]/button[2]")));
        Thread.sleep(200);
        c1.click();
        /*        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();*/
//        String text = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText();
//        String lastNumber = text.replaceAll(".*?(\\d+)\\s*条$", "$1");
//        assert Integer.parseInt(lastNumber) == lastSize-1;
    }

    //检查搜索功能是否可以使用
    public void searchLastTest() throws InterruptedException {
        Utils.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys("测试题库");
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[1]/form/div/div[3]/div/div/div[2]/div/div/div/div/div/div[2]/button")).click();
        //之前可能成功创建过，所以判断》=2
        assert Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size() >= 2;
        new Actions(driver).click(Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[1]/form/div/div[3]/div/div/div[2]/div/div/div/div/div/div[2]/button"))).sendKeys("第").perform();
        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[1]/form/div/div[3]/div/div/div[2]/div/div/div/div/div/div[2]/button")).click();
        assert Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr")).size() >= 5;

        Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[1]/form/div/div[3]/div/div/div[2]/div/div/div/div/div/div[1]/button")).click();
        Thread.sleep(200);
//        assert Utils.findElement(By.xpath("//*[@id=\"name\"]")).getAttribute("value") == null;
        String text = Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/ul/li[1]")).getText();
        String lastNumber = text.replaceAll(".*?(\\d+)\\s*条$", "$1");
//        assert Integer.parseInt(lastNumber) == lastSize-1;
    }
    //批量删除
    public void batchDelete() throws InterruptedException {
        for(int i=0;i<10;i++){
            driver.navigate().refresh();
            Utils.findElement(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[2]/td[9]"));
            int size = Utils.findElements(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[2]/td[9]/div/div")).size();
//            Thread.sleep(500);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"sk-layout\"]/div/div/section/div[2]/main/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/table/tbody/tr[2]/td[9]/div/div["+ size +"]"))).click();
            WebElement clickButton = Utils.findElement(By.xpath("/html/body/div[4]/div/div/ul/li[3]"));
            wait.until(ExpectedConditions.elementToBeClickable(clickButton)).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[5]/div/div[2]/div/div[2]/div/div/div[2]/button[2]"))).click();
        }
    }

    public void test() throws InterruptedException {
        checkPage();
//        batchDelete();
        newTestFail();
        newTestSuccess();
        createProblem();
        manage();
        deleteFirstTest();
        searchLastTest();
    }
}
