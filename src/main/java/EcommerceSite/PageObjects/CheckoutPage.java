package EcommerceSite.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage{
    public CheckoutPage(WebDriver driver){
        super(driver);
    }

    @FindBy(partialLinkText = "Place Order")
    WebElement placeOrder;

    public void clickPlaceOrder(){
        clickM(placeOrder);
    }
}
