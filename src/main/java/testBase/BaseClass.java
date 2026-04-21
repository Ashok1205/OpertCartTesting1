package testBase;

import io.github.bonigarcia.wdm.WebDriverManager;
import net.bytebuddy.utility.RandomString;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {
   public  WebDriver driver;
public Logger logger ;
public Properties prop ;

    @BeforeClass
    @Parameters({"os" , "browser"})
    public void setUp( String os , String br ) throws IOException {
        FileInputStream fileInputStream = new FileInputStream("config.properties");
        prop = new Properties();
        prop.load(fileInputStream);

logger = LogManager.getLogger(this.getClass());

        switch (br.toLowerCase()) {
            case "chrome":
              // WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
            case "edge":
              //  WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            default:
                System.out.println("invalid driver");
                return;

        }

        driver.get(prop.getProperty("appUrl"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        logger.info("**************************Website sucessfully launched *************************");
    }

    @AfterClass
    public void tearDown() {
        logger.info("**************************Website sucessfully closed *************************");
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
