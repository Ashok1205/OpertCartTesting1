package PageOblectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyLoginDetails extends BasePage{
    public MyLoginDetails(WebDriver driver) {
        super(driver);}
    @FindBy(id= "input-email")
    WebElement userEmail ;
    @FindBy(id ="input-password")
    WebElement userPassword ;
    @FindBy (xpath = "//input[@value=\"Login\"]")
    WebElement logInButton ;

    public void getUserEmail (String email){
        userEmail.sendKeys(email);
    }

    public void getUserPassword(String password) {
        userPassword.sendKeys(password);
    }

    public void clickLoginBuuton(){
        logInButton.click();
    }
}
