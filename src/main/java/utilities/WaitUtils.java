package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * WaitUtils provides reusable explicit waits used across all pages.
 */
public final class WaitUtils {

    private WaitUtils() {
    }

    /**
     * Wait until element is visible on the page
     */
    public static WebElement waitForVisibility(WebDriver driver, By locator) {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(FrameworkConstants.EXPLICIT_WAIT));
             return wait .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait until element becomes clickable
     *
     * @return
     */
    public static WebElement waitForClickable(WebDriver driver, By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(FrameworkConstants.EXPLICIT_WAIT))
                .until(ExpectedConditions.elementToBeClickable(locator));

    }

    /**
     * Wait until element is present in DOM
     *
     * @return
     */
    public static WebElement waitForPresence(WebDriver driver, By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(FrameworkConstants.EXPLICIT_WAIT))
                .until(ExpectedConditions.presenceOfElementLocated(locator));

    }

    public static void waitForInVisibilityWithCustomTimeout(WebDriver driver, By locator, long timeoutInSeconds) {

        new WebDriverWait(driver, Duration.ofSeconds(FrameworkConstants.OTP_TIMEOUT))
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Wait until ALL elements are visible (Used for dynamic dropdowns)
     */
    public static List<WebElement> waitForAllVisible(WebDriver driver, By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(FrameworkConstants.EXPLICIT_WAIT))
                .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }


}
