package PageOblectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends  BasePage{

    public MyAccountPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//div[@id=\"content\"]//h2[contains(text(),\"My Account\")]")
    WebElement MyAccount ;

    @FindBy (xpath = "//span[contains(text(),\"My Account\")]")
    WebElement myAccountHeader ;

    @FindBy(xpath = "//div[@class=\"list-group\"]//a[contains(text(),\"Logout\")]")
    WebElement logOut ;

    public boolean setMyAccount() {
        try {
          return (MyAccount.isDisplayed())  ;
        } catch (Exception e) {
            return false;
        }

    }
    public void clickMyAccount(){
        myAccountHeader.click();
    }
    public void clickLogOut(){
        logOut.click();
    }

}
