package factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import utilities.ConfigReader;

import java.net.URL;

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverFactory() {}

    public static WebDriver initializeDriver(String browser) {

        String runMode = ConfigReader.get("runMode");
        String remoteUrl = ConfigReader.get("remote.url");
        try {
            if (runMode.equalsIgnoreCase("remote")) {

                driver.set(createRemoteDriver(browser, remoteUrl));
            } else {
                driver.set(createLocalDriver(browser));
            }

            getDriver().manage().window().maximize();
            return getDriver();

        } catch (Exception e) {
            throw new RuntimeException("Driver initialization failed", e);
        }
    }

    // ================= LOCAL =================
    private static WebDriver createLocalDriver(String browser) {

        return switch (browser.toLowerCase()) {

            case "chrome" -> {
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--disable-notifications");
                yield new ChromeDriver(options);
            }

            case "edge" -> {
                WebDriverManager.edgedriver().setup();
                yield new EdgeDriver();
            }

            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions options = new FirefoxOptions();
                options.addPreference("dom.webnotifications.enabled", false);
                yield new FirefoxDriver(options);
            }

            default -> throw new IllegalArgumentException(
                    "Local browser not supported: " + browser);
        };
    }

    // ================= REMOTE (GRID) =================
    private static WebDriver createRemoteDriver(String browser, String remoteUrl) throws Exception {

        return switch (browser.toLowerCase()) {

            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--disable-notifications");
                yield new RemoteWebDriver(new URL(remoteUrl), options);
            }

            case "edge" -> {
                EdgeOptions options = new EdgeOptions();
                yield new RemoteWebDriver(new URL(remoteUrl), options);
            }

            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                options.addPreference("dom.webnotifications.enabled", false);
                yield new RemoteWebDriver(new URL(remoteUrl), options);
            }

            default -> throw new IllegalArgumentException(
                    "Remote browser not supported: " + browser);
        };
    }

    // ================= ACCESS =================
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            throw new IllegalStateException("Driver is not initialized.");
        }
        return driver.get();
    }

    // ================= CLEANUP =================
    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
