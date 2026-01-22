package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

private final By dashBoardText= By.xpath("//header[@class='oxd-topbar']/div/div/span/h6");

private final By  defaultSelectedMenu=By.xpath("//a[@class='oxd-main-menu-item active']/span");
private final By  loggedUser=By.xpath("//span[@class='oxd-userdropdown-tab']/p");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public String defaultSelectedMenu(){

        return getText(defaultSelectedMenu);

    }

    public String getDashboardTitleText(){

        return getText(dashBoardText);
    }

    public String getActiveUserName(){

        return getText(loggedUser);
    }

    public UserLogoutPage navigateToDashboardPage(){
        defaultSelectedMenu();
        getDashboardTitleText();
        getActiveUserName();
        return new UserLogoutPage(driver);
    }


}
