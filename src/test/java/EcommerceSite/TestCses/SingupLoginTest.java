package EcommerceSite.TestCses;

import EcommerceSite.BaseClass;
import EcommerceSite.PageObjects.SingUpPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.Settings;

import java.io.*;
import java.util.Properties;


public class SingupLoginTest extends BaseClass {

    @Test(description = "Register User ", groups = {"Regression", "Smoke"})
    public void verify_SingUp() throws FileNotFoundException, IOException {

        logger.info("**verify_SingUp started**");
        SingUpPage HP = new SingUpPage(driver);
        logger.info("**Click singup | Login link**");
        HP.clickSingUp_LogIn();
        HP.singupUser("SingupName");

        HP.setPassword("welcome@12");
        HP.setFirstName("ToufiqueK");
        HP.setLastName("khan");
        HP.setAddress("Street 104, Alabama");
        HP.setCity("Taxses");
        HP.setState("Alabama");
        HP.setzip("10234");
        HP.setPhone("9064591967");

        HP.Creat_Acct();
        logger.info("**Account Created**");

        String accountCreatCfnMsg = HP.getAccountConfirmationMsg();
        Assert.assertEquals(accountCreatCfnMsg, "ACCOUNT CREATED!");
        logger.info("**Account Created confirm**");

        HP.clickContinue();
//        HP.deleteAccount();
        HP.logout_Acct();

    }




    @Test( description = "Register User with existing email", groups = {"Regression", "Smoke"})
    public void validateExistingLogIn(){
        logger.info("**validateExistingLogIn**");
        SingUpPage HP = new SingUpPage(driver);
        HP.clickSingUp_LogIn();
//        HP.setloginUserMail("imtrying11@gmail.com");
        HP.setloginUserMail(Settings.getGlobalProperty("ExistingEmail"));
//        HP.setloginUserPassword("welcome@12");
        HP.setloginUserPassword(Settings.getGlobalProperty("ExistingPassword"));
        HP.sub_LogIn();
    }


    @Test(description = "Login User with incorrect email and password", groups = {"Regression", "Smoke"})
    public void validateIncorrectLogIn(){
        logger.info("**validateIncorrectLogIn**");
        SingUpPage HP = new SingUpPage(driver);
        HP.clickSingUp_LogIn();
        HP.setloginUserMail(Settings.getGlobalProperty("IncorrectEmail"));
        HP.setloginUserPassword(Settings.getGlobalProperty("IncorrectPassword"));
        HP.sub_LogIn();

        String loginIncorrectMSg = HP.getIncorrectLoginErrorMsg();
        Assert.assertEquals(loginIncorrectMSg, "Your email or password is incorrect!");
    }



}
