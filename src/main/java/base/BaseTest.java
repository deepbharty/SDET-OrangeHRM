package base;

import factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import utilities.ConfigReader;

public class BaseTest {

    protected WebDriver driver;

    @Parameters("browser")
    @BeforeClass(alwaysRun = true)
    public void setup(@Optional String xmlBrowser) {

        // 🔹 Decide browser source
        String browser;
        if (xmlBrowser != null) {
            browser = xmlBrowser;              // from testng.xml
        } else {
            browser = ConfigReader.get("browser"); // from config.properties
        }

        String url = ConfigReader.get("url");

        DriverFactory.initializeDriver(browser);
        driver = DriverFactory.getDriver();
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
