package EcommerceSite;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import org.apache.commons.io.FileUtils;


public class BaseClass {
    public  static  WebDriver driver;
    public SoftAssert softAssert;
    public Logger logger;

    @BeforeMethod(alwaysRun = true)
    public void setUp(){
        //Logger
        logger = LogManager.getLogger(this.getClass());

        driver = new ChromeDriver();
        driver.get("https://automationexercise.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        softAssert = new SoftAssert();
    }

    @AfterMethod(alwaysRun = true)
    public void closed(){
        driver.close();
    }

    public String Capturescreenshoot(String name) throws IOException {
        String timeFormet = new SimpleDateFormat("yyyyMMddmmss").format(new Date());

        TakesScreenshot ts = (TakesScreenshot) driver;
        File scouceScreenshotFile = ts.getScreenshotAs(OutputType.FILE);
        String targetFilePath = System.getProperty("user.dir") + "\\screenshot\\" + name + "_" + timeFormet + ".png";
        File targetFile = new File(targetFilePath);
        FileUtils.copyFile(scouceScreenshotFile, targetFile);
//        scouceScreenshotFile.renameTo(targetFile);
        return targetFilePath;
    }

    public void assertIfVisible(WebElement webElement){
        softAssert.assertTrue(webElement.isDisplayed() );
    }

    public void assertIfVisible(WebElement element, String msg){
        softAssert.assertTrue(element.isDisplayed(), msg );
    }

    public void assertAttribute(String actual, String expected){
        try {
            Assert.assertEquals(actual, expected);
        }catch (Throwable e){
            Assert.fail("Expected value " + expected + " Actual value " + actual);
        }
    }

}
