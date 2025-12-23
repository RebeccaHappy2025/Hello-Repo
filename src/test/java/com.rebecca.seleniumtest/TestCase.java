package com.rebecca.seleniumtest;


import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class TestCase {
    public WebDriver webDriver;
    @Test
    public void openBaidu() {

        webDriver.get("https://www.baidu.com");
        webDriver.findElement(By.id("kw")).sendKeys("Selenium 学习");
        webDriver.findElement(By.id("su")).click();

    }

    @Test
    public void testName(){
        webDriver.get("https://www.baidu.com");
        webDriver.findElement(By.name("wd")).sendKeys("find element by name");
        webDriver.findElement(By.id("su")).click();

    }

    @Test
    public void testClass() {
        webDriver.get("https://www.baidu.com");
        webDriver.findElement(By.className("s_ipt")).sendKeys("Find element by className");
        webDriver.findElement(By.className("s_btn")).click();
        //by className 不允许包含空格
    }

    @Test
    public void testXPath(){
        webDriver.get("https://www.ctrip.com/");
        webDriver.findElement(By.xpath("//a[@title=\"关闭\" and text()=\"×\"]")).click();
        webDriver.findElement(By.xpath("//div[@class = \"travelMap_title_uUrEZ\" and text() = \"旅游地图\"]")).click();


    }
    @Test
    public void testCss(){
        webDriver.get("https://ctrip.com");
        //关闭 浮屏广告
        webDriver.findElement(By.cssSelector("a[href=\"javascript:;\"]")).click();
        //输入关键词
        webDriver.findElement(By.cssSelector("input[id=\"keyword\"]")).sendKeys("希尔顿");
        //点击搜索按钮
        webDriver.findElement(By.cssSelector("span[class=\"hs_text_kq4fu\"]")).click();

    }

    @Test
    public void testActions(){
        webDriver.get("https://www.bilibili.com");
        Actions actions = new Actions(webDriver);
        WebElement baseEle = webDriver.findElement(By.xpath("//*[@id=\"i_cecream\"]/div[2]/div[1]/div[1]/ul[1]/li[6]/a"));
        //System.out.println("find baseEle success");
        actions.moveToElement(baseEle);
        System.out.println("move it success");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        WebElement hoverEle = webDriver.findElement(By.xpath("//*[@id=\"i_cecream\"]/div[2]/div[1]/div[1]/ul[1]/li[6]/div/div/div/div[1]/a[1]/div[1]"));
        System.out.println("find hoverele");
        actions.moveToElement(hoverEle).click().perform();

        }

   @Test
   /**
    * webElement 类的常用API click(),clear(),sendkeys()
    * getTagName(),getAttrbute(),getText(),isDisplayed()
    */
   public void testAPI1() throws InterruptedException {
        webDriver.get("https://www.baidu.com");
        Thread.sleep(3000);
        WebElement search = webDriver.findElement(By.xpath("//*[@id=\"kw\"]"));
       System.out.println(search.getTagName());
       System.out.println(search.getAttribute("id"));
       System.out.println(search.getText());
       //System.out.println(search.getCssValue("陈妍希《狙击蝴蝶》开播"));
       System.out.println(search.isDisplayed());
//        search.sendKeys("Rebecca is good");
//        Thread.sleep(3000);
//       System.out.println("sendkeys action is done");
//       webDriver.findElement(By.xpath("//*[@id=\"kw\"]")).clear();
//       System.out.println("clear action is done");
//       Thread.sleep(2000);
//       webDriver.findElement(By.xpath("//*[@id=\"kw\"]")).sendKeys("bilibili");

   }

    @Test
    /**
     * webDriver 库的常用API 方法
     * get()-发送访问URL
     * getCurrentURL - 返回当前页面URL-String
     * getTitle - 返回当前页面 title-String
     * getPageSource - 返回页面source code
     */
    public void testWebDriverAPI1(){
        webDriver.get("https://www.bilibili.com");
        String URL1= webDriver.getCurrentUrl();
        System.out.println("url:"+URL1);
        System.out.println("Title is "+webDriver.getTitle());
        System.out.println("Source code is :\n"+webDriver.getPageSource());
    }

@Test
/**
 * Navigation
 * navigate.to - 导航到指定URL
 * navigate.forward - 向前
 * navigate.back -向后
 */
    public void testNavigation() throws InterruptedException {
        webDriver.get("https://www.baidu.com");
        System.out.println("1-百度");
        WebDriver.Navigation navigation = webDriver.navigate();
        navigation.to("https://www.bilibili.com");
        System.out.println("navigate to bilibili");
        Thread.sleep(2000);
        navigation.back();
        System.out.println("navigate back to baidu");
        Thread.sleep(2000);
        navigation.forward();
        System.out.println("navigate to bilibili");
        Thread.sleep(2000);
}

@Test
/**
 * 测试Alert 类中accept/dismiss 方法
 */
public void testAlert(){
        webDriver.get("https://www.baidu.com");
        //找到元素且点击
        webDriver.findElement(By.id("")).click();
        //将光标切换到弹出框内
        Alert alert = webDriver.switchTo().alert();
        //点击同意/确定 类似按钮
        alert.accept();
        //点击取消按钮
        alert.dismiss();

}

@Test
public void testWindow(){
    /**
     * getWindowHandlers-获得窗口句柄
     */
    webDriver.get("https://www.baidu.com");
    webDriver.findElement(By.xpath("//*[@id=\"hotsearch-content-wrapper\"]/li[1]/a")).click();
    Set<String> handles = webDriver.getWindowHandles();
    //System.out.println(handles);
    for(String handle:handles){
        //System.out.println("for cycle success");
        webDriver.switchTo().window(handle);
        if(!webDriver.getTitle().equals("百度一下，你就知道")){
            String searchText = webDriver.findElement(By.id("chat-textarea")).getText();
            System.out.println("get text success");
            System.out.println(searchText);}
    }

}

@Test
/**
 */
public void testSelect() throws InterruptedException {
    webDriver.get("https://www.bilibili.com");
    webDriver.findElement(By.xpath("//*[@id=\"i_cecream\"]/div[2]/div[1]/div[1]/ul[2]/li[1]/li/div/div/span")).click();

    System.out.println("denglu");
    Thread.sleep(3000);
    //点击注册
    webDriver.findElement(By.xpath("//div[@class = \"btn_other\" and text() = \"注册\"]")).click();
    System.out.println("zhuce");
    Thread.sleep(2000);
    WebElement tel =  webDriver.findElement(By.xpath("/html/body/div[3]/div/div[4]/div[2]/div[3]"));
    //Input input = new Input();
//    Select sel = new Select(tel);
//    System.out.println(sel.getOptions());
    System.out.println("sel");
    //Actions action = new Actions(webDriver);
    //action.moveToElement(login);

    }

    @Test
    public void actionTest() throws InterruptedException {
    webDriver.get("https://www.jd.com");
    WebElement figniture =webDriver.findElement(By.xpath("//*[@id=\"J_cate\"]/ul/li[2]/a[1]"));
    Actions actions = new Actions(webDriver);
    actions.moveToElement(figniture).perform();
    Thread.sleep(3000);
    actions.clickAndHold();
    Thread.sleep(2000);

    }

    @Test
    public void takeScreenShotTest(){
    webDriver.get("https://bilibili.com");
    TakesScreenshot screenShot=(TakesScreenshot) webDriver;
    File screenFile = screenShot.getScreenshotAs(OutputType.FILE);
        System.out.println(screenFile.getAbsolutePath());
       // webDriver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);


        //FileUtils.copyRecursive(targetPath,"//Users//banruijuan//Downloads//");

    }



    //测试用例之前的浏览器启动
    @BeforeClass
    public void setUpEnv(){
        Path p1 = Paths.get("src","drivers","chromedriver");
        //System.setProperties("webdriver.chrome.driver", p1.toAbsolutePath().toString());
        System.setProperty("webdriver.chrome.driver",p1.toAbsolutePath().toString());
        //创建浏览器
        webDriver = new ChromeDriver();
        //最大化浏览器
        webDriver.manage().window().maximize();
    }
    //测试之后浏览器的关闭
    @AfterClass
    public void endEnv(){
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        webDriver.quit();
    }
}
