package EcommerceSite.TestCses;

import EcommerceSite.BaseClass;
import EcommerceSite.PageObjects.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.Settings;


//Place Order: Register while Checkout
public class PlaceOrderTest extends BaseClass {

    @Test(description = "Place Order: Register while Checkout", groups = {"Regression", "Smoke"})
    public void PlaceOrderRegisterwhileCheckout() throws InterruptedException {
        logger.info("**PlaceOrderRegisterwhileCheckout started**");
        SingUpPage SUP = new SingUpPage(driver);
        PLPPage PLP = new PLPPage(driver);
        CartPage CT = new CartPage(driver);
        CheckoutPage checkout = new CheckoutPage(driver);
        PaymentPage payment = new PaymentPage(driver);

//        SUP.clickSingUp_LogIn();
//        SUP.setloginUserMail("ExistingEmail");
//        SUP.setloginUserPassword("ExistingPassword");
//        SUP.sub_LogIn();
        PLP.productTabClick();

        PLP.getLoginHeader();
        logger.info("**Chcking the product availality**");
        Assert.assertTrue(PLP.areProductsAvailable());
        logger.info("**Adding product to the cart**");
        PLP.addToCartProductNumber(4);
        PLP.addToCartProductNumber(5);
        PLP.goToCart();
        logger.info("**verifying the cart**");
        assertIfVisible(CT.getShoppingCart(), "Shopping Cart");
        CT.clickProceedToCheckout();
        CT.clickRegisterLogin();


//
//        SUP.setSingupName("Toufique2");
//        SUP.setSingupEmail("209imtrying0@gmail.com");
//        SUP.sub_SingUp();
        logger.info("**Entering new register details**");
        SUP.singupUser("signupName2");

        SUP.setPassword("welcome@12");
        SUP.setFirstName("ToufiqueK");
        SUP.setLastName("khan");
        SUP.setAddress("Street 104, Alabama");
        SUP.setCity("Taxses");
        SUP.setState("Alabama");
        SUP.setzip("10234");
        SUP.setPhone("9064591967");
        SUP.Creat_Acct();
        logger.info("**verifying new account**");
        String accountCreatCfnMsg = SUP.getAccountConfirmationMsg();
        Assert.assertEquals(accountCreatCfnMsg, "ACCOUNT CREATED!");
        logger.info("**New account created sucessfully!**");
        SUP.clickContinue();
        assertAttribute(SUP.getLoggedInAs(), Settings.getGlobalProperty("signupName2"));
        PLP.goToCart();
        assertIfVisible(CT.getShoppingCart());
        CT.clickProceedToCheckout();
        checkout.clickPlaceOrder();
        logger.info("**verying the payment page**");
        assertIfVisible(payment.getPaymentHeading());
        logger.info("**fill payment information**");
        payment.fillPaymentInfo("nameOnCard", "cardNumber", "cvv", "expiryMonth", "expiryYear");
        logger.info("**placed order**");
        payment.clickPlaceOrder();
        assertAttribute(payment.getOrderPlaced(), Settings.getGlobalProperty("orderPlacedTxt"));
        SUP.deleteAccount();
        assertAttribute(SUP.getAccountDeleteMsg(), Settings.getGlobalProperty("accountDeletedMsg"));
        SUP.clickContinue();
    }
}







