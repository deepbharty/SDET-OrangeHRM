package test;

import base.BaseTest;
import models.User;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.OrangeHRMLoginPage;
import pages.UserLogoutPage;
import utilities.ConfigReader;

public class UserLogOutTest extends BaseTest {



    @BeforeClass

    public void loginSetup(){
        User user=new User(ConfigReader.get("username"),ConfigReader.get("password"));
        OrangeHRMLoginPage loginPage=new OrangeHRMLoginPage(driver);
       // loginPage.login(user.getUsername(), user.getPassword());
        loginPage.orangeHRMUserLogin(user.getUsername(), user.getPassword());

        UserLogoutPage logout=new UserLogoutPage(driver);
        DashboardPage dashboard=new DashboardPage(driver);
        logout=dashboard.navigateToDashboardPage();

    }

    @Test(priority = 0)
    public void clickOnUserProfileSection(){
        UserLogoutPage logout=new UserLogoutPage(driver);
        logout.clickOnUserProfileIcon();
    }

    @Test(priority = 1)
    public void clickOnLogoutOption(){
        UserLogoutPage logout=new UserLogoutPage(driver);
        logout.logoutOptionClick();
    }
}
