package test;

import base.BaseTest;
import models.User;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.OrangeHRMLoginPage;
import utilities.ConfigReader;

public class UserDashboardTest extends BaseTest {

    @BeforeClass

    public void loginSetup(){
        User user=new User(ConfigReader.get("username"),ConfigReader.get("password"));
        OrangeHRMLoginPage loginPage=new OrangeHRMLoginPage(driver);
        loginPage.login(user.getUsername(), user.getPassword());

    }

    @Test(priority = 0)
    public void getDefaultSelectedMenu(){
        DashboardPage dashboard=new DashboardPage(driver);
       String text= dashboard.defaultSelectedMenu();

       System.out.println("Default selected Menu is :- "+text );
    }

    @Test(priority = 1)
    public void getDashboardTitle(){
        DashboardPage dashboard=new DashboardPage(driver);
        String text= dashboard.getDashboardTitleText();
        System.out.println("Default selected Menu is :- "+text );
    }

    @Test(priority = 2)
    public void validateLoggedInUserName(){
        DashboardPage dashboard=new DashboardPage(driver);
        String text= dashboard.getActiveUserName();
        System.out.println("Default selected Menu is :- "+text );
    }




}
