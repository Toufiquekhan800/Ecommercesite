package EcommerceSite.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v128.animation.model.ViewOrScrollTimeline;
import org.openqa.selenium.support.FindBy;
import utils.Settings;

import java.util.List;

public class PLPPage extends BasePage{
    public PLPPage(WebDriver driver){
        super(driver);
    }


    @FindBy(xpath = "//a[@href='/products']")
    WebElement productTab;

    @FindBy(xpath = "//div[@class=\"features_items\"]/h2")
    WebElement allProductsHeading;


    @FindBy(xpath = "//div[@id='cartModal']/following-sibling::div")
    List<WebElement> products;

    @FindBy(xpath = "//input[@id='search_product']")
    WebElement searchProductField;

    @FindBy(xpath = "//button[@id='submit_search']")
    WebElement submitSearch;


    @FindBy(xpath = "//h2[normalize-space()='Searched Products']")
    WebElement searchProductHeading;

    @FindBy(partialLinkText = "Cart")
    private WebElement cartButton;

    @FindBy(xpath = "//button[normalize-space()='Continue Shopping']")
    WebElement shoppingContinue;





    //METHOD
    public void productTabClick(){
        productTab.click();
    }

    public WebElement getLoginHeader(){
        return allProductsHeading;
    }

    public boolean areProductsAvailable(){
        return !products.isEmpty();
    }

    public void clickViewCartOnProduct(int num){
        WebElement product = products.get(num);
        scrollTillelement(product);
        WebElement viewProductCTA = product.findElement(By.partialLinkText("View Product"));
        clickM(viewProductCTA);
    }

    public void searhProduct(String productName){
        scrollTillelement(searchProductField);
        sendKeys(searchProductField, Settings.getGlobalProperty(productName));
        clickM(submitSearch);
    }

    public WebElement getSearchedProductsHeading(){
        return searchProductHeading;
    }


//    addToCartProductNumber
    public void addToCartProductNumber(int num) throws InterruptedException {
        WebElement product = products.get(num);
        scrollTillelement(product);
        WebElement addToCartCTA = product.findElements(By.tagName("a")).get(0);
        WebElement addToCartCTAsecondInner = product.findElements(By.tagName("a")).get(1);
        actionMoveToElement(product);
        Thread.sleep(2000);
        actionClick(addToCartCTAsecondInner);
        waitTillElementVisible(shoppingContinue);
        clickM(shoppingContinue);
    }


    public void goToCart(){
        clickM(cartButton);
    }


}
