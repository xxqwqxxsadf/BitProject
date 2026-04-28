package org.example.comment;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.List;

public class Utils {
    public static WebDriver driver = null;
    public static WebDriverWait wait = null;
    public static String loginpage = "http://49.235.61.184:8080/user/login";
    public static String registerpage = null;
    public static String homepage = null;
    public static String projectpage = null;
    public static String exercisepage = null;
    public static String MyBankpage = null;
    public static String issummessagepage = null;
    public static String mynotepage = null;
    public static String templateCenter = null;
    public static String organization = null;
    public static String jobroles = null;
    public static String customsettings = null;
    public static String mysettion = null;
    //页面句柄
    public static String loginHandle = null;

    public Utils(String url) {
        driver = createDriver();
        System.out.println("发送请求"+url);
        driver.get(url);
    }

    public static WebDriver createDriver() {
        if(driver == null) {
            System.setProperty("webdriver.edge.driver","D:\\edgedriver_win64\\msedgedriver.exe");   //设置win系统属性
            EdgeOptions options = new EdgeOptions();    //浏览器配置
            options.addArguments("--remote-allow-origins=*");
            driver = new EdgeDriver(options);   //将配置添加到浏览器中
            driver.manage().timeouts().implicitlyWait(Duration.ofMillis(100));   //这是隐式等待时间。
            wait = new WebDriverWait(driver, Duration.ofSeconds(5));    //显示等待
        }
        return driver;
    }

    public static void ScreenShot(){
        SimpleDateFormat s1 = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat s2 = new SimpleDateFormat("HH-mm-ss-SS");
        String className = Thread.currentThread().getStackTrace()[2].getClassName();
        String methodName = Thread.currentThread().getStackTrace()[2].getMethodName();
        String time1 = s1.format(System.currentTimeMillis());
        String time2 = s2.format(System.currentTimeMillis());
        String filename = "./src/main/java/org/example/images/"+time1+"/"+className+"/"+methodName+"/"+time2+".png";

        File secfile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(secfile,new File(filename));
        } catch (IOException e) {
            System.out.println("截图失败");
            throw new RuntimeException(e);
        }
    }

    //查找元素,添加显示等待。
    public static WebElement findElement(By by) {
        return wait.until(d -> d.findElement(by));  //重写findelement方法。添加显示等待时间。
    }

/*
    public static WebElement find(By by){
        return wait.until(ExpectedConditions.)
    }*/
/*    public static WebElement findElement(By by) {
        return wait.until(new ExpectedCondition<WebElement>() {
            @Override
            public WebElement apply(WebDriver d) {
                try {
                    return d.findElement(by);
                } catch (NoSuchElementException e) {
                    return null;  // 返回null会让until继续等待
                }
            }
        });
    }*/

    public static WebElement findElement1(By by) {
        return new WebDriverWait(driver, Duration.ofMillis(10)).until(d -> d.findElement(by));  //重写findelement方法。添加显示等待时间。
    }

    public static List<WebElement> findElements(By by) {
        return wait.until(d -> {
            List<WebElement> elements = d.findElements(by);
            // ✅ 返回空列表，而不是null
            return elements;  // 即使空列表也返回
        });
    }

}
