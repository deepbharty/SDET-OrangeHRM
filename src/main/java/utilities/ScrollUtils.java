package utilities;

import factory.DriverFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class ScrollUtils {

    // Private constructor to prevent instantiation
    private ScrollUtils() {}

    private static WebDriver getDriver() {
        WebDriver driver = DriverFactory.getDriver();

        if (driver == null) {
            throw new IllegalStateException(
                    "WebDriver is not initialized. Cannot perform scrolling operation."
            );
        }
        return driver;
    }

    private static JavascriptExecutor getJS() {
        return (JavascriptExecutor) getDriver();
    }

    // ==========================================
    // 1. Scroll Element To Center (Most Used)
    // ==========================================
    public static void scrollToElementCenter(WebElement element) {

        if (element == null) {
            throw new IllegalArgumentException("WebElement cannot be null.");
        }

        getJS().executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});",
                element
        );
    }

    // ==========================================
    // 2. Scroll To Bottom Of Page
    // ==========================================
    public static void scrollToBottom() {
        getJS().executeScript(
                "window.scrollTo(0, document.body.scrollHeight);"
        );
    }

    // ==========================================
    // 3. Scroll To Top Of Page
    // ==========================================
    public static void scrollToTop() {
        getJS().executeScript(
                "window.scrollTo(0, 0);"
        );
    }

    // ==========================================
    // 4. Scroll By Pixel
    // ==========================================
    public static void scrollByPixel(int x, int y) {
        getJS().executeScript(
                "window.scrollBy(arguments[0], arguments[1]);",
                x, y
        );
    }

    // ==========================================
    // 5. Scroll Inside Div (Container Scroll)
    // ==========================================
    public static void scrollInsideDiv(WebElement divElement) {

        if (divElement == null) {
            throw new IllegalArgumentException("Div element cannot be null.");
        }

        getJS().executeScript(
                "arguments[0].scrollTop = arguments[0].scrollHeight;",
                divElement
        );
    }

    // ==========================================
    // 6. Infinite Scroll (Dynamic Pages)
    // ==========================================
    public static void infiniteScroll(int maxScrolls, int waitMillis) {

        JavascriptExecutor js = getJS();

        long lastHeight = (long) js.executeScript(
                "return document.body.scrollHeight"
        );

        for (int i = 0; i < maxScrolls; i++) {

            js.executeScript(
                    "window.scrollTo(0, document.body.scrollHeight);"
            );

            try {
                Thread.sleep(waitMillis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Scroll interrupted", e);
            }

            long newHeight = (long) js.executeScript(
                    "return document.body.scrollHeight"
            );

            if (newHeight == lastHeight) {
                break;
            }

            lastHeight = newHeight;
        }
    }
}