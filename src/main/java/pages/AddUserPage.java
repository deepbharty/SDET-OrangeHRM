package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddUserPage extends BasePage {

    private final By adminMenu=By.xpath("(//ul[@class='oxd-main-menu']/li)[1]/a/span");
    private final By addUserButton=By.xpath("//div[@class='orangehrm-header-container']/button");

    private final By userRoleDropdown=By.xpath("(//div[@class='oxd-select-text oxd-select-text--active'])[1]");
    private final By selectAdminOption=By.xpath("//div[@role='listbox']/div[2]/span");

    private final By statusDropdown=By.xpath("(//div[@class='oxd-select-text oxd-select-text--active'])[2]");
    private final By selectEnableOption=By.xpath("//div[@role='listbox']/div[2]/span");

    private final By employeeNameField= By.xpath("//input[@placeholder='Type for hints...']");
    private final By usernameField=By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
    private final By employeeList=By.xpath("//div[@role='listbox']");

    private final By passwordField= By.xpath(" (//input[@type='password'])[1]");
    private final By confirmPasswordField=By.xpath("(//input[@type='password'])[2]");

    private final By cancelButton= By.xpath("//button[normalize-space()='Cancel']");
    private final By saveButton=By.xpath("//button[@type='submit']");


    public AddUserPage(WebDriver driver) {
        super(driver);
    }


    public void adminMenuClick(){

        click(adminMenu);
    }

    public  void addUserButtonClick(){

        click(addUserButton);
    }

    public void selectUserRole(){

        click(userRoleDropdown);
        click(selectAdminOption);
    }

public void setUserStatus(){

        click(statusDropdown);
        click(selectEnableOption);
}

public void enterEmployeeName(String employeeName ){

      //  type(employeeNameField,employeeName);

    selectFromDynamicDropdown(employeeNameField,employeeList,employeeName);
}

    public void enterUserName(String username){

        type(usernameField,username);
    }

    public void setPassword(String password){

        type(passwordField,password);
    }

    public void setConfirmPassword(String confirmPassword){

        type(confirmPasswordField,confirmPassword);
    }

    public  void saveButtonClick(){
        click(saveButton);
    }

}
