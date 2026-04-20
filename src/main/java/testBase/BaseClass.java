package testBase;

import net.bytebuddy.utility.RandomString;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

public class BaseClass {
   public  WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://tutorialsninja.com/demo/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }


    public String randonString() {
        String generateRandomString = RandomStringUtils.randomAlphabetic(5);
        return generateRandomString;
    }

    public String randonNumeric() {
        String generateRandomNumeric = RandomStringUtils.randomNumeric(10);
        return generateRandomNumeric;
    }

    public String randomAlphaNumeric() {
        String generateRandomString = RandomStringUtils.randomAlphabetic(3);
        String generateRandomNumeric = RandomStringUtils.randomNumeric(4);

        return generateRandomString + generateRandomNumeric;
    }

}
