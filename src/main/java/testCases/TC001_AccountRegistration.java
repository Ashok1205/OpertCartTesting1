package testCases;

import PageOblectModel.LogInPage;
import PageOblectModel.RegistrationPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import testBase.BaseClass;

public class TC001_AccountRegistration extends BaseClass {

    @Test
    public void fillRegistrationDetails (){

        LogInPage logInPage = new LogInPage(driver);
logInPage.clickMyAccount();
logInPage.clickRegistrationLink();
        logger.info("**************************Registration Page sucessfully launched *************************");
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.setFirstName(randonString());
        registrationPage.setLastName(randonString());
        registrationPage.setEmail(randomAlphaNumeric() + "@gmail.com");
        registrationPage.setTelePhone(randonNumeric());

        String alphaNumeric = randomAlphaNumeric() ;
        registrationPage.setPassword(alphaNumeric);
        registrationPage.setConformPassword(alphaNumeric);

        registrationPage.ClickAgreeCheckBox();
        registrationPage.clickContinueBtn();

        registrationPage.sucessMsg().equalsIgnoreCase("Your Account Has Been Created!");
        logger.info("**************************Your Account Has Been Created!  *************************");
        registrationPage.clickContinueBtn2();
    }
}
