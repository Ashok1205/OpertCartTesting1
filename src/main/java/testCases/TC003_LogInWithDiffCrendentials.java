package testCases;

import PageOblectModel.BasePage;
import PageOblectModel.LogInPage;
import PageOblectModel.MyAccountPage;
import PageOblectModel.MyLoginDetails;
import org.testng.Assert;
import org.testng.annotations.Test;
import testBase.BaseClass;
import utilis.DataProviderClass;

public class TC003_LogInWithDiffCrendentials extends BaseClass {


        @Test(dataProvider = "LogInData", dataProviderClass = DataProviderClass.class)

        public void userLogIneithDiffCrendentials (String email, String passWord, String expResult) {



                logger.info("**************************HomePage  sucessfully launched *************************");
                LogInPage logInPage = new LogInPage(driver);
                logInPage.clickMyAccount();
                logInPage.clickLoginPage();

                logger.info("**************************LogInPage Page sucessfully launched *************************");
                MyLoginDetails myLoginDetails = new MyLoginDetails(driver);
                myLoginDetails.getUserEmail(email);
                myLoginDetails.getUserPassword(passWord);
                myLoginDetails.clickLoginBuuton();

                MyAccountPage myAccountPage = new MyAccountPage(driver);
                boolean isLoggedIn = myAccountPage.setMyAccount();
            System.out.println(isLoggedIn);
              //  Assert.assertTrue(isLoggedIn);

                if(expResult.equalsIgnoreCase("valid")) {

                    Assert.assertTrue(isLoggedIn);
                    myAccountPage.clickLogOut();

                } else {

                    Assert.assertFalse(isLoggedIn);

                }


            logger.info("**************************Finished testing TC003 *************************");

        }

}
