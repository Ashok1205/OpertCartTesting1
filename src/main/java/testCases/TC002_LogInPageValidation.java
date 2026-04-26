package testCases;

import PageOblectModel.LogInPage;
import PageOblectModel.MyAccountPage;
import PageOblectModel.MyLoginDetails;
import org.testng.Assert;
import org.testng.annotations.Test;
import testBase.BaseClass;

public class TC002_LogInPageValidation extends BaseClass {

    @Test
    public void logInAsUser(){

        logger.info("**************************HomePage  sucessfully launched *************************");
        LogInPage logInPage = new LogInPage(driver);
        logInPage.clickMyAccount();
        logInPage.clickLoginPage();

        logger.info("**************************LogInPage Page sucessfully launched *************************");
        MyLoginDetails myLoginDetails = new MyLoginDetails(driver);
        myLoginDetails.getUserEmail(prop.getProperty("email"));
        myLoginDetails.getUserPassword(prop.getProperty("password"));
        myLoginDetails.clickLoginBuuton();

        MyAccountPage myAccountPage = new MyAccountPage(driver);
        boolean isLoggedIn = myAccountPage.setMyAccount();

        Assert.assertTrue(isLoggedIn);



        logger.info("**************************User  sucessfully lOGGEDiN *************************");




    }
}
