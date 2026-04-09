package EcommerceSite.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage{

    public CartPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//li[contains(text(), \"Shopping Cart\")]")
    WebElement shoppingCart;

//    @FindBy(xpath = "//a[contains(text(), \"Proceed To Checkout\")]")
//    WebElement proceedToCheckout;

    @FindBy(xpath = "//button[contains(text(), \"Continue On Cart\")]")
    WebElement ContinueOnCart;

    @FindBy(partialLinkText = "Register / Login")
    WebElement RegisterLoginLink;

    @FindBy(partialLinkText = "Proceed To Checkout")
    WebElement proceedToCheckout;


    //METHOD
    public WebElement getShoppingCart(){
        return shoppingCart;
    }

    public void clickProceedToCheckout(){
        clickM(proceedToCheckout);
    }

    public void clickRegisterLogin(){
        clickM(RegisterLoginLink);
    }



}
