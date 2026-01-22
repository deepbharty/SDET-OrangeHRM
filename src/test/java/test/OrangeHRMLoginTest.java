package test;

import base.BaseTest;
import models.User;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.OrangeHRMLoginPage;
import utilities.ConfigReader;

public class OrangeHRMLoginTest extends BaseTest {

@Test(priority =0)
    public void enterUserName( ){

        User user=new User(ConfigReader.get("username"),ConfigReader.get("password"));

        OrangeHRMLoginPage loginPage=new OrangeHRMLoginPage(driver);

        loginPage.enterUserName(user.getUsername());
    }

    @Test(priority =1)
    public void enterPassword( ){

        User user=new User(ConfigReader.get("username"),ConfigReader.get("password"));

        OrangeHRMLoginPage loginPage=new OrangeHRMLoginPage(driver);

        loginPage.enterPassword(user.getPassword());
    }

    @Test(priority =2)
    public void clickOnLoginButton( ){

        OrangeHRMLoginPage loginPage=new OrangeHRMLoginPage(driver);

      loginPage.loginButtonClick();
    }






}
