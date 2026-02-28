package com.test;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.json.JSONUtil;
import com.test.port.YTPortMysqlResp;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <p> </p>
 * <p>Copyright: Copyright (C) 2022 XXX, Inc. All rights reserved. </p>
 * <p>Company: 上海赢他网络科技有限公司</p>
 *
 * @author: Chuved
 * @since: 2024/4/18
 */
@Slf4j
public class YtPortPageCrawler {

    public static void main(String[] args) {
        //加载 chromedriver 驱动
        WebDriver driver = null;
        try {
            System.setProperty("webdriver.chrome.driver", "D:\\Devtools\\chromedirver11405735199\\chromedriver.exe");
            ChromeOptions options = new ChromeOptions();
            // 是否开启无痕
            showChrome(options,false);
            // 打开一个浏览器窗口
            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
            // 打开赢他链接
            driver.navigate().to("https://erp.erp-sit.yintaerp.com/yinta-portal-h5/login?redirectUrl=https%3A%2F%2Ferp.erp-sit.yintaerp.com%2Fyinta-portal-h5%2Fhome");
            // 等待yinta登录页面页面加载完
            waitPageLoadComplete(driver);

            // 等待账号密码输入框加载完成
            expWaitForElement(driver,"/html/body/div/div/div/div[3]/form/div[1]/div/div/div/input");

            driver.findElement(By.xpath("/html/body/div/div/div/div[3]/form/div[1]/div/div/div/input")).sendKeys("YTWH008");
            driver.findElement(By.xpath("/html/body/div/div/div/div[3]/form/div[2]/div/div/div/input")).sendKeys("Dzh123456799##");
            // 点击登录按钮
            driver.findElement(By.xpath("/html/body/div/div/div/div[3]/form/div[4]/div/button")).click();
            // 等待登录成功后的页面加载完
            waitPageLoadComplete(driver);

            if(!expWaitForElement(driver,"/html/body/div[1]/section/header/div[1]/div[3]/ul/li[11]/span")){
                System.out.println("物流tab标签等待超时");
                return;
            }
            // 点击物流标签
            driver.findElement(By.xpath("/html/body/div[1]/section/header/div[1]/div[3]/ul/li[11]/span")).click();
            // 等待物流标签页面加载完
            waitPageLoadComplete(driver);

           if(!expWaitForElement(driver,"/html/body/div[1]/section/header/div[1]/div[3]/ul/li[11]/span")){
                System.out.println("物流tab标签等待超时");
                return;
            }
            // 点击物流标签
            driver.findElement(By.xpath("/html/body/div[1]/section/header/div[1]/div[3]/ul/li[11]/span")).click();
            // 等待物流标签页面加载完
            waitPageLoadComplete(driver);

            // 等待页面加载完成，最长等待时间为3秒
            String logisticsXpath = "/html/body/div[1]/section/section/aside/div[2]/div/div[1]/div/ul/li[1]/div";
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(logisticsXpath)));
            if(!expWaitForElement(driver,logisticsXpath)){
                System.out.println("头程物流tab标签等待超时");
                return;
            }
            // 头程物流tab
            WebElement logisticsElement = driver.findElement(By.xpath(logisticsXpath));
            // 创建鼠标属性方法，鼠标悬停到头程物流上
            Actions action= new Actions(driver);
            action.moveToElement(logisticsElement).perform();

            // 港口信息点击
           if(!expWaitForElement(driver,"/html/body/div[2]/div[4]/div/ul/li[11]/span")){
                System.out.println("港口tab标签等待超时");
                return;
            }
            driver.findElement(By.xpath("/html/body/div[2]/div[4]/div/ul/li[11]/span")).click();
            // 等待港口信息页面加载完毕
            waitPageLoadComplete(driver);

            // 取消鼠标悬停
            WebElement vueHmm = driver.findElement(By.id("app"));
            action.moveToElement(vueHmm).perform();

            // 切换vue页面iframe
            WebElement logisticsWebElement = driver.findElement(By.xpath("/html/body/div[1]/section/section/section/main/div/ul/li[2]/div/iframe"));
            driver.switchTo().frame(logisticsWebElement);

            // 获取table
            if(!expWaitForElement(driver,"/html/body/div/div/div/div/div[3]/div[1]/div[3]/table")){
                System.out.println("港口table等待超时");
                return;
            }
           WebElement table = driver.findElement(By.xpath("/html/body/div/div/div/div/div[3]/div[1]/div[3]/table"));
           // 解析表格
           parseTableToPortResp(table);
        } catch (Exception e) {
            System.out.println("抓取港口数据失败");
           // TODO 异常处理，失败后将业务单号记录到补偿表
           throw new RuntimeException(e);
        } finally {
            if(Objects.nonNull(driver)){
                // 释放资源
                driver.quit();
            }
        }

    }

    // 是否开启无痕
    private static void showChrome(ChromeOptions options,boolean headless) {
        // 无浏览器模式
        if(headless){
            options.addArguments("--headless");
        }else{
            //禁用浏览器正在被自动化程序控制的提示  ,但是高版本不生效
            options.addArguments("--disable-infobars");
        }
    }

    /**
     * 解析表格
     * @param table
     */
    private static void parseTableToPortResp(WebElement table) {
        // 遍历表格获取数据
        List<WebElement> rows = table.findElements(By.tagName("tr"));
        System.out.println("                                                         ");
        System.out.println("------------------页面table数据解析开始----------------------- ");
        System.out.println("                                                         ");
        List<YTPortMysqlResp> portMysqlRespList = new ArrayList<>();
        for(WebElement row:rows){
            List<WebElement> cols= row.findElements(By.tagName("td"));
            StringBuilder sb = new StringBuilder();
            String[] portStrArr = new String[8];
            int i = 0;
            for(WebElement col:cols){
                sb.append(col.getText() + " ");
                portStrArr[i++] = col.getText();
            }
            if(cols.size() > 7){
                YTPortMysqlResp portMysqlResp = new YTPortMysqlResp();
                portMysqlResp.setPortName(portStrArr[0]);
                portMysqlResp.setPortNameEn(portStrArr[1]);
                portMysqlResp.setTmsPortTypeDesc(portStrArr[2]);
                portMysqlResp.setPortCode(portStrArr[3]);
                portMysqlResp.setPortTypeDesc(portStrArr[4]);
                portMysqlResp.setStatusDesc(portStrArr[5]);
                portMysqlResp.setCreateTime(portStrArr[6]);
                portMysqlRespList.add(portMysqlResp);
            }
            System.out.println(sb + "\t");
        }
        System.out.println("                                                         ");
        System.out.println("------------------页面table数据解析结束----------------------- ");
        System.out.println("                                                         ");
        System.out.println(CharSequenceUtil.format("组装后的数据portMysqlRespList: {}", JSONUtil.toJsonStr(portMysqlRespList)));
    }

    /**
     * 等待页面加载完毕
     * @param driver
     */
    private static void waitPageLoadComplete(WebDriver driver) {
        // 等待港口信息页面加载完
        while (true) {
            if (((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete")) {
                break;
            }
        }
    }

    /**
     * 等待元素出现
     * @param driver
     * @param xpath
     * @return
     */
    public static boolean expWaitForElement(WebDriver driver,String xpath){
        try{
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            System.out.println("crawler success 元素已出现：xpath:"+xpath);
            return true;
        }catch(Exception e){
            System.out.println("crawler fail 元素未出现：xpath:"+xpath);
            throw new RuntimeException(e);
        }
    }
}
