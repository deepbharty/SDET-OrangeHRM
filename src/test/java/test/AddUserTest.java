package test;

import base.BaseTest;
import models.User;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.AddUserPage;
import pages.OrangeHRMLoginPage;
import utilities.ConfigReader;
import utilities.TestDataReader;

public class AddUserTest extends BaseTest {


    @BeforeClass

    public void setUp(){

        User user=new User(ConfigReader.get("username"),ConfigReader.get("password"));

        OrangeHRMLoginPage loginPage=new OrangeHRMLoginPage(driver);

        loginPage.orangeHRMUserLogin(user.getUsername(), user.getPassword());

    }

    @Test(priority=0)

    public void clickOnAdminMenu(){

        AddUserPage addUserPage=new AddUserPage(driver);
        addUserPage.adminMenuClick();
    }

    @Test(priority=1)

    public void clickOnAddButton(){

        AddUserPage addUserPage=new AddUserPage(driver);
        addUserPage.addUserButtonClick();
    }

    @Test(priority=2)


    public void userRoleSelection() throws InterruptedException {

        AddUserPage addUserPage=new AddUserPage(driver);
        addUserPage.selectUserRole();

        Thread.sleep(4000);
    }



    @Test(priority=3)

    public void enterEmployeeName(){

        AddUserPage addUserPage=new AddUserPage(driver);
        addUserPage.enterEmployeeName(TestDataReader.get("addAdminUser.employeeName"));

    }


    @Test(priority=4)

    public void userStatusSelection() throws InterruptedException {

        AddUserPage addUserPage=new AddUserPage(driver);
        addUserPage.setUserStatus();

        Thread.sleep(4000);
    }

    @Test(priority=5)
    public void enterUserName(){

        AddUserPage addUserPage=new AddUserPage(driver);
        addUserPage.enterUserName(TestDataReader.get("addAdminUser.username"));

    }

    @Test(priority=6)
    public void enterPassword(){

        AddUserPage addUserPage=new AddUserPage(driver);
        addUserPage.setPassword(TestDataReader.get("addAdminUser.password"));

    }


    @Test(priority=7)
    public void enterConfirmPassword(){

        AddUserPage addUserPage=new AddUserPage(driver);
        addUserPage.setConfirmPassword(TestDataReader.get("addAdminUser.confirmPassword"));

    }

    @Test(priority=8)
    public void clickOnSaveButton() throws InterruptedException {

        AddUserPage addUserPage=new AddUserPage(driver);
        addUserPage.saveButtonClick();

        Thread.sleep(5000);
    }


}
