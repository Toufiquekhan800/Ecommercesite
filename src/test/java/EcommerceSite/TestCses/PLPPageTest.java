package EcommerceSite.TestCses;

import EcommerceSite.BaseClass;
import EcommerceSite.PageObjects.PLPPage;
import EcommerceSite.PageObjects.SingUpPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.Settings;

public class PLPPageTest extends BaseClass {

    @Test(description = "Verify All Products and product detail page", groups = {"Regression", "Sanity" })
    public void verifyProdutListPage(){
        PLPPage PLP = new PLPPage(driver);
        SingUpPage HP = new SingUpPage(driver);
        HP.clickSingUp_LogIn();
        HP.clickSingUp_LogIn();
        HP.setloginUserMail(Settings.getGlobalProperty("ExistingEmail"));
        HP.setloginUserPassword(Settings.getGlobalProperty("ExistingPassword"));
        HP.sub_LogIn();
        PLP.productTabClick();

        PLP.getLoginHeader();
        Assert.assertTrue(PLP.areProductsAvailable());
        PLP.clickViewCartOnProduct(1);
    }

    @Test (description = "Verify Search Product", groups = {"Regression", "Sanity"})
    public void verifySearchProduct(){
        PLPPage PLP = new PLPPage(driver);
        SingUpPage HP = new SingUpPage(driver);
        HP.clickSingUp_LogIn();
        HP.clickSingUp_LogIn();
        HP.setloginUserMail(Settings.getGlobalProperty("ExistingEmail"));
        HP.setloginUserPassword(Settings.getGlobalProperty("ExistingPassword"));
        HP.sub_LogIn();
        PLP.productTabClick();

        PLP.getLoginHeader();
        Assert.assertTrue(PLP.areProductsAvailable());
        PLP.searhProduct("searchProduct");
        assertIfVisible(PLP.getSearchedProductsHeading());
    }


}
