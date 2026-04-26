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


    public boolean setMyAccount() {
        try {
          return (MyAccount.isDisplayed())  ;
        } catch (Exception e) {
            return false;
        }

    }

}
