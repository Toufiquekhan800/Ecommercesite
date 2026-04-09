package EcommerceSite.PageObjects;

import dev.failsafe.internal.util.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;



public class BasePage {

    WebDriver driver;
    public JavascriptExecutor js;
    public Actions actions;
    WebDriverWait wait;


    public BasePage(WebDriver driver){
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    public void scrollTillelement(WebElement webElement){
        js.executeScript("arguments[0].scrollIntoView(true);",  webElement);
    }

    public void waitTillElementVisible(WebElement webElement){
        wait.until(ExpectedConditions.visibilityOf(webElement));
    }

    public void clickM(WebElement element){
        element.click();
    }

    public void actionClick(WebElement webElement){
        actions.click(webElement).perform();
    }



    public void sendKeys(WebElement element, String value){
        try {
            element.sendKeys(value);
        }catch (Exception e){
            throw e;
        }

    }

    public void actionMoveToElement(WebElement webElement){
        actions.moveToElement(webElement).perform();
    }






}
