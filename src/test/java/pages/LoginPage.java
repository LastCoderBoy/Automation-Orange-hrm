package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameField = By.name("username");
    private final By passwordField = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By errorMessage = By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']");
    private final By usernameRequiredError = By.xpath("//div[@class='orangehrm-login-slot-wrapper']//div[1]//div[1]//span[1]");
    private final By passwordRequiredError = By.xpath("//div[@class='orangehrm-login-form']//div[2]//div[1]//span[1]");

    public LoginPage(WebDriver driver) {
        super(driver);
        waitForVisible(usernameField);
    }

    public void setUsername(String username) {
        set(usernameField, username);
    }

    public void setPassword(String password) {
        set(passwordField, password);
    }

    public void clickLoginButton(){
        click(loginButton);
    }


    public DashboardPage loginAsValidUser(String username, String password) {
        set(usernameField, username);
        set(passwordField, password);
        click(loginButton);
        return new DashboardPage(driver);
    }

    public LoginPage loginAsInvalidUser(String username, String password) {
        set(usernameField, username);
        set(passwordField, password);
        click(loginButton);
        return this;
    }

    public String getErrorMessage() {
        waitForVisible(errorMessage);
        return find(errorMessage).getText();
    }

    public String getUsernameRequiredError() {
        waitForVisible(usernameRequiredError);
        return find(usernameRequiredError).getText();
    }

    public String getPasswordRequiredError() {
        waitForVisible(passwordRequiredError);
        return find(passwordRequiredError).getText();
    }
}
