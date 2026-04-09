package EcommerceSite.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.Settings;


public class SingUpPage extends BasePage{
    public SingUpPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//a[normalize-space()='Signup / Login']")
    WebElement SingUp_LoginLink;

    public void clickSingUp_LogIn(){
        SingUp_LoginLink.click();
    }

    //name
    @FindBy(xpath = "//input[@placeholder='Name']")
    WebElement Name;
    //name
    @FindBy(xpath = "//input[@placeholder='Name']")
    WebElement NameField;

    //mail
    @FindBy(xpath = "//input[@data-qa='signup-email']")
    WebElement Email;
    //mail
    @FindBy(xpath = "//input[@data-qa='signup-email']")
    WebElement EmailField;

    //SingIn button
    @FindBy(xpath = "//*[@data-qa='signup-button']")
    WebElement Sing_Up;

    //Password
    @FindBy(xpath = "//input[@id='password']")
    WebElement Password;

    //First Name
    @FindBy(xpath = "//input[@id='first_name']")
    WebElement first_name;

    //Last_name
    @FindBy(xpath = "//input[@id='last_name']")
    WebElement last_name;

    //Address
    @FindBy(xpath = "//input[@id='address1']")
    WebElement Address;

    //state
    @FindBy(xpath = "//input[@id='state']")
    WebElement State;

    //city
    @FindBy(xpath = "//input[@id='city']")
    WebElement City;

    //ZipCode
    @FindBy(xpath = " //input[@id='zipcode']")
    WebElement Zip_code;

    //Phone
    @FindBy(xpath = " //input[@id='mobile_number']")
    WebElement Phone;


    //Create Account Button
    @FindBy(xpath = "//button[normalize-space()='Create Account']")
    WebElement creat_acct;


    //SingUp Sucessful MSG
    @FindBy(xpath = "//b[normalize-space()='Account Created!']")
    WebElement accountCreatesuccesmsg;


    //Continue BTN after account create
    @FindBy(xpath = "//a[normalize-space()='Continue']")
    WebElement continueButton;

    //Continue BTN after account create
    @FindBy(xpath = "//a[normalize-space()='Logout']")
    WebElement Logout;


    //Delete Account
    @FindBy(xpath = "//a[normalize-space()='Delete Account']")
    WebElement DeleteAccount;

    //Login User Email
    @FindBy(xpath = "//input[@data-qa='login-email']")
    WebElement loginUserMail;

    //Login User Password
    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement loginUserPassword;

    //Login User Btn
    @FindBy(xpath = "//button[normalize-space()='Login']")
    WebElement loginUserBtn;

    //Incorrect login error msg
    @FindBy(xpath = "//p[normalize-space()='Your email or password is incorrect!']")
    WebElement incorrectLoginErrorMsg;

    @FindBy(css = ".fa-user+b")
    WebElement loggedInASText;

    @FindBy(xpath = "//h2[@data-qa= \"account-deleted\"]/b")
    WebElement deleteAccount;











    //METHOD

    public void setSingupName(String name){
        Name.sendKeys(name);
    }

    public void setSingupEmail(String mail){
        Email.sendKeys(mail);
    }

    public void sub_SingUp(){
        Email.submit();
    }

    public void singupUser(String name){
        sendKeys(NameField, Settings.getGlobalProperty(name));
        String email = "user" + System.currentTimeMillis() + "@testmail.com";
        sendKeys(EmailField, email);
        clickM(Sing_Up);
    }



    public void setPassword(String password){
        Password.sendKeys(password);
    }

    public void setFirstName(String firstName){
        first_name.sendKeys(firstName);
    }

    public void setLastName(String lastName){
        last_name.sendKeys(lastName);
    }


    public void setAddress(String address){
        Address.sendKeys(address);
    }

    public void setState(String state){
        State.sendKeys(state);
    }

    public void setCity(String city){
        City.sendKeys(city);
    }

    public void setzip(String zip){
        Zip_code.sendKeys(zip);
    }

    public void setPhone(String contact){
        Phone.sendKeys(contact);
    }

    //create acct
    public void Creat_Acct(){
        scrollTillelement(creat_acct);
        creat_acct.click();
    }

    //click continue
    public void clickContinue(){
        continueButton.click();
    }

    //LogOut
    public void logout_Acct(){
        Logout.click();
    }

    //validae cnfm msg
    public String getAccountConfirmationMsg(){
        try{
            return(accountCreatesuccesmsg.getText());
        }catch (Exception e){
            return (e.getMessage());
        }
    }



    //Delete Account
    public void deleteAccount(){
        DeleteAccount.click();
    }



    //LOGIN WITH EXISING DATA
    public void setloginUserMail(String name){
        loginUserMail.sendKeys(name);
    }

    public void setloginUserPassword(String mail){
        loginUserPassword.sendKeys(mail);
    }

    public void sub_LogIn(){
        loginUserBtn.submit();
    }


    //incorrectLoginErrorMsg
    public String getIncorrectLoginErrorMsg(){
        try {
            return (incorrectLoginErrorMsg.getText());
        }catch (Exception e){
            return (e.getMessage());
        }
    }

    public String getLoggedInAs(){
        return loggedInASText.getText();
    }

    public String getAccountDeleteMsg(){
        waitTillElementVisible(deleteAccount);
        return deleteAccount.getText();
    }




}




