package tests.login;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test
    public void testLogin_ShouldShowErrorMessage() {
        // Given
        loginPage.setUsername("Admin");
        loginPage.setPassword("qwerty");

        // When
        loginPage.clickLoginButton();
        String actualErrorMessage = loginPage.getErrorMessage();

        // Then
        Assert.assertTrue(actualErrorMessage.contains("Invalid credentials"));
    }

    @Test
    public void testLogin_shouldShowRequiredError() {
        // Given & When
        loginPage.clickLoginButton();
        String requiredUsernameError = loginPage.getUsernameRequiredError();
        String requiredPasswordError = loginPage.getPasswordRequiredError();

        // Then
        Assert.assertTrue(requiredUsernameError.contains("Required"));
        Assert.assertTrue(requiredPasswordError.contains("Required"));

    }

    @Test
    public void testLogin_ShouldShowUsernameRequiredError_WhenUsernameNotEntered() {
        // Given & When
        loginPage.setPassword("qwerty");
        loginPage.clickLoginButton();
        String requiredUsernameError = loginPage.getUsernameRequiredError();

        // Then
        Assert.assertTrue(requiredUsernameError.contains("Required"));
    }

    @Test
    public void testLogin_ShouldShowPasswordRequiredError_WhenPasswordNotEntered() {
        loginPage.setUsername("Admin");
        loginPage.clickLoginButton();
        String requiredPasswordError = loginPage.getPasswordRequiredError();

        // Then
        Assert.assertTrue(requiredPasswordError.contains("Required"));
    }

}
