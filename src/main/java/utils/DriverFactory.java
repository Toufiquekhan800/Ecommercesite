package utils;

import org.openqa.selenium.WebDriver;

public class DriverFactory {

    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();


    public void getDriver(){


    }
}
