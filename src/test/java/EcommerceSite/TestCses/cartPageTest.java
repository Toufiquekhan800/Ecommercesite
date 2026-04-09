package EcommerceSite.TestCses;

import EcommerceSite.BaseClass;
import EcommerceSite.PageObjects.PLPPage;
import EcommerceSite.PageObjects.SingUpPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class cartPageTest extends BaseClass {

    @Test(description = "Add products in cart and verify the products", groups = {"Regression", "Smoke", "Sanity"})
    public void addProductsAndVerifyInCart() throws InterruptedException {
        SingUpPage SUP = new SingUpPage(driver);
        PLPPage PLP = new PLPPage(driver);

        SUP.clickSingUp_LogIn();
        SUP.setloginUserMail("ExistingEmail");
        SUP.setloginUserPassword("ExistingPassword");
        SUP.sub_LogIn();
        PLP.productTabClick();

        PLP.getLoginHeader();
        Assert.assertTrue(PLP.areProductsAvailable());
        PLP.addToCartProductNumber(1);
        PLP.addToCartProductNumber(3);
        PLP.goToCart();
    }


    @Test(description = "Verify Product quantity in Cart", groups = {"Regression", "Smoke", "Sanity"})
    public void validateProductQuantityInCart(){
        SingUpPage SUP = new SingUpPage(driver);
        PLPPage PLP = new PLPPage(driver);

        SUP.clickSingUp_LogIn();
        SUP.setloginUserMail("ExistingEmail");
        SUP.setloginUserPassword("ExistingPassword");
        SUP.sub_LogIn();
        PLP.productTabClick();

        PLP.getLoginHeader();
        Assert.assertTrue(PLP.areProductsAvailable());
        PLP.clickViewCartOnProduct(5);
    }
}
