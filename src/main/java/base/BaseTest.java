package base;

import factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import utilities.ConfigReader;



public class BaseTest {

    protected WebDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        String browser = ConfigReader.get("browser");
        String url = ConfigReader.get("url");

        driver = DriverFactory.initializeDriver(browser);
        driver.navigate().to(url);

        System.out.println("Browser initialized: " + browser);
        System.out.println("Opening URL: " + url);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
        System.out.println("Browser closed.");
    }
}
