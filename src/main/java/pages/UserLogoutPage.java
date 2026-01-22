package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UserLogoutPage extends BasePage {

    private final By userProfileIcon= By.className("oxd-userdropdown-tab");
    private final By logout=By.xpath("//a[contains(text(),'Logout')]");


    public UserLogoutPage(WebDriver driver) {
        super(driver);
    }

    public void clickOnUserProfileIcon(){
        click(userProfileIcon);
    }

    public void logoutOptionClick(){
        click(logout);
    }
}
