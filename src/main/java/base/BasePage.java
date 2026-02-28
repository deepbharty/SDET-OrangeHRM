package base;

import interfaces.IActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utilities.ScrollUtils;
import utilities.WaitUtils;

import java.util.List;

public abstract class BasePage implements IActions {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {

        this.driver = driver;
    }

    @Override
    public void click(By locator) {
        WebElement element = WaitUtils.waitForClickable(driver, locator);
        ScrollUtils.scrollToElementCenter(element);
        element.click();
    }

    @Override
    public void type(By locator, String text) {
        WebElement element = WaitUtils.waitForVisibility(driver, locator);
        ScrollUtils.scrollToElementCenter(element);
        element.click();
        element.clear();
        element.sendKeys(text);
    }

    @Override
    public void clear(By locator) {
        WebElement element=WaitUtils.waitForClickable(driver,locator);
    }

    @Override
    public String getText(By locator) {
        WebElement element = WaitUtils.waitForVisibility(driver, locator);
        return element.getText();
    }

    @Override
    public boolean isItemDisplayed(By locator) {
        WebElement element = WaitUtils.waitForVisibility(driver, locator);
        return element.isDisplayed();
    }

    public boolean isElementEnabled(By locator) {
        WebElement element = WaitUtils.waitForClickable(driver, locator);
      return element.isEnabled();

    }
    public void selectFromDynamicDropdown(By inputLocator, By optionsLocator, String value) {

        driver.findElement(inputLocator).sendKeys(value);

        List<WebElement> list = WaitUtils.waitForAllVisible(driver, optionsLocator);

        for (WebElement ele : list) {
            if (ele.getText().trim().equalsIgnoreCase(value)) {
                ele.click();
                break;
            }
        }
    }
}
