package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.ScrollUtils;

public class OrangeHRMLoginPage extends BasePage {

    private final By userName=By.name("username");
    private final By pass=By.name("password");
    private  final By loginButton=By.xpath("//button[@type='submit']");

    public OrangeHRMLoginPage(WebDriver driver) {

        super(driver);
    }

    public void enterUserName(String username){
     //   click(userName);
        clear(userName);
        type(userName,username);
    }

    public void enterPassword(String password){
       // click(pass);
        clear(pass);
        type(pass,password);
    }

    public void loginButtonClick(){

       // ScrollUtils.scrollToElementCenter(By loginButton);
        click(loginButton);
    }

    public void login(String username, String password){

        enterUserName(username);
        enterPassword(password);

        loginButtonClick();
    }

    public DashboardPage orangeHRMUserLogin(String username,String password){

         login(username,password);
        return new DashboardPage(driver);
    }

}
