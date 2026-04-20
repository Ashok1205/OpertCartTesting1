package PageOblectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "input-firstname")
    WebElement firstName;

    @FindBy(id = "input-lastname")
    WebElement lastName;

    @FindBy(id = "input-email")
    WebElement email;

    @FindBy(id = "input-telephone")
    WebElement telePhone;

    @FindBy(id = "input-password")
    WebElement password;

    @FindBy(id = "input-confirm")
    WebElement conformPassword;

    @FindBy(xpath = "//input[@name = \"agree\"]")
    WebElement agreeCheckBox ;

    @FindBy(xpath = "//input[@class= \"btn btn-primary\"]")
    WebElement regPageContinueBtn ;

    @FindBy(xpath ="//div[@id =\"content\"]/h1")
    WebElement accountCreationSucessPage ;

    @FindBy(xpath = "//div[@class =\"buttons\"]/div/a")
    WebElement sucessPageContinueBtn ;


    public void setFirstName (String uName){
        firstName.sendKeys(uName);
    }

    public void setLastName(String lName) {
        lastName.sendKeys(lName);
    }

    public void setEmail (String eMailAddress){
        email.sendKeys(eMailAddress);
    }

    public void setTelePhone (String phNo){
        telePhone.sendKeys(phNo);
    }
    public void setPassword (String pWord){
        password.sendKeys(pWord);
    }

    public void setConformPassword (String pWord){
        conformPassword.sendKeys(pWord);
    }


    public void ClickAgreeCheckBox(){
        agreeCheckBox.click();
    }

    public void clickContinueBtn(){
        regPageContinueBtn.click();
    }

    public String sucessMsg(){
        return accountCreationSucessPage.getText();

    }
    public void clickContinueBtn2(){
        sucessPageContinueBtn.click();
    }
}
