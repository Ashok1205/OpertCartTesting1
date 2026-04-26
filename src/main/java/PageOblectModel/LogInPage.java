package PageOblectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogInPage extends  BasePage{
    public LogInPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//span[contains(text(),\"My Account\")]")
    WebElement myAccount ;

    @FindBy(xpath = "//a[contains(text(),\"Register\")]")
    WebElement registerationLink ;

    @FindBy(xpath = "//a[contains(text(),\"Login\")]")
    WebElement logInpage ;

public void clickMyAccount(){
    myAccount.click();
}

public void clickRegistrationLink(){
    registerationLink.click();
}

    public void clickLoginPage(){
        logInpage.click();
    }
}
