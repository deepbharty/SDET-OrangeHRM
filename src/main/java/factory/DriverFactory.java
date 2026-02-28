package factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import utilities.ConfigReader;
import utilities.LoggerUtils;

import java.net.URL;

public final class DriverFactory {

    private static final Logger log =
            LoggerUtils.getLogger(DriverFactory.class);

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverFactory() {}

    public static WebDriver initializeDriver(String browser) {

        String runMode = ConfigReader.get("runMode");
        String remoteUrl = ConfigReader.get("remote.url");

        log.info("Initializing driver...");
        log.info("Run Mode: " + runMode);
        log.info("Browser: " + browser);

        try {
            if (runMode.equalsIgnoreCase("remote")) {
                log.info("Creating Remote WebDriver with URL: " + remoteUrl);
                driver.set(createRemoteDriver(browser, remoteUrl));
            } else {
                log.info("Creating Local WebDriver");
                driver.set(createLocalDriver(browser));
            }

            getDriver().manage().window().maximize();
            log.info("Browser window maximized");

            return getDriver();

        } catch (Exception e) {
            log.error("Driver initialization failed", e);
            throw new RuntimeException("Driver initialization failed", e);
        }
    }

    // ================= LOCAL =================
    private static WebDriver createLocalDriver(String browser) {

        log.info("Setting up local browser: " + browser);

        return switch (browser.toLowerCase()) {

            case "chrome" -> {
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--disable-notifications");
                log.info("Launching Chrome browser");
                yield new ChromeDriver(options);
            }

            case "edge" -> {
                WebDriverManager.edgedriver().setup();
                log.info("Launching Edge browser");
                yield new EdgeDriver();
            }

            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions options = new FirefoxOptions();
                options.addPreference("dom.webnotifications.enabled", false);
                log.info("Launching Firefox browser");
                yield new FirefoxDriver(options);
            }

            default -> {
                log.error("Unsupported local browser: " + browser);
                throw new IllegalArgumentException(
                        "Local browser not supported: " + browser);
            }
        };
    }

    // ================= REMOTE (GRID) =================
    private static WebDriver createRemoteDriver(String browser, String remoteUrl) throws Exception {

        log.info("Setting up remote browser: " + browser);

        return switch (browser.toLowerCase()) {

            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--disable-notifications");
                log.info("Connecting to Selenium Grid: " + remoteUrl);
                yield new RemoteWebDriver(new URL(remoteUrl), options);
            }

            case "edge" -> {
                EdgeOptions options = new EdgeOptions();
                log.info("Connecting to Selenium Grid: " + remoteUrl);
                yield new RemoteWebDriver(new URL(remoteUrl), options);
            }

            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                options.addPreference("dom.webnotifications.enabled", false);
                log.info("Connecting to Selenium Grid: " + remoteUrl);
                yield new RemoteWebDriver(new URL(remoteUrl), options);
            }

            default -> {
                log.error("Unsupported remote browser: " + browser);
                throw new IllegalArgumentException(
                        "Remote browser not supported: " + browser);
            }
        };
    }

    // ================= ACCESS =================
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            log.error("Driver accessed before initialization.");
            throw new IllegalStateException("Driver is not initialized.");
        }
        return driver.get();
    }

    // ================= CLEANUP =================
    public static void quitDriver() {
        if (driver.get() != null) {
            log.info("Closing browser");
            driver.get().quit();
            driver.remove();
            log.info("Driver session cleaned up successfully");
        }
    }
}