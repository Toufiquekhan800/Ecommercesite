package EcommerceSite.PageObjects;

import net.bytebuddy.implementation.bind.annotation.Super;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.Settings;

public class PaymentPage extends BasePage{

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//li[contains(text(), \"Payment\")]")
    WebElement paymentText;

    @FindBy(name="name_on_card")
    WebElement nameField;

    @FindBy(xpath = "//*[contains(@class, \"form-group\")]/child::input[@name=\"card_number\"]")
    WebElement cardNumberField;

    @FindBy(name = "cvc")
    WebElement cvvField;

    @FindBy(name="expiry_month")
    WebElement expiryMonthField;

    @FindBy(name="expiry_year")
    WebElement expiryYearField;

    @FindBy(xpath = "//button[@data-qa=\"pay-button\"]")
    WebElement payButtonField;

    @FindBy(xpath = "//h2[@data-qa=\"order-placed\"]/b")
    WebElement orderPlacedText;



    public  WebElement getPaymentHeading(){
        return paymentText;
    }

    public void fillPaymentInfo(String name, String cardnumber, String cvv, String expiryMonth, String expiryYear){
        sendKeys(nameField, Settings.getGlobalProperty(name));
        sendKeys(cardNumberField, Settings.getGlobalProperty(cardnumber));
        sendKeys(cvvField, Settings.getGlobalProperty(cvv));
        sendKeys(expiryMonthField, Settings.getGlobalProperty(expiryMonth));
        sendKeys(expiryYearField, Settings.getGlobalProperty(expiryYear));
    }

    public void clickPlaceOrder(){
        clickM(payButtonField);
    }

    public String getOrderPlaced(){
        waitTillElementVisible(orderPlacedText);
        return orderPlacedText.getText();
    }
}

