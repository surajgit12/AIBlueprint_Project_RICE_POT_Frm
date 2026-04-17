package com.salesforce.qa.tests;

import com.salesforce.qa.base.BaseTest;
import com.salesforce.qa.pages.LoginPage;
import com.salesforce.qa.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void initPage() {
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1, description = "Verify error message with invalid username and valid password")
    public void verifyInvalidUsernameValidPassword() {
        try {
            String validPassword = ConfigReader.getProperty("valid.password");

            loginPage.doLogin("invalid_user_xyz@nonexistent.com", validPassword);

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message is not displayed for invalid username");

            String errorText = loginPage.getErrorMessage();
            Assert.assertFalse(errorText.isEmpty(),
                    "Error message text is empty for invalid username");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Invalid username test failed: " + e.getMessage());
        }
    }

    @Test(priority = 2, description = "Verify error message with valid username and invalid password")
    public void verifyValidUsernameInvalidPassword() {
        try {
            String validUsername = ConfigReader.getProperty("valid.username");

            loginPage.doLogin(validUsername, "WrongPassword@12345");

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message is not displayed for invalid password");

            String errorText = loginPage.getErrorMessage();
            Assert.assertFalse(errorText.isEmpty(),
                    "Error message text is empty for invalid password");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Invalid password test failed: " + e.getMessage());
        }
    }

    @Test(priority = 3, description = "Verify error message with both empty username and empty password")
    public void verifyEmptyUsernameEmptyPassword() {
        try {
            loginPage.doLogin("", "");

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message is not displayed for empty credentials");

            String errorText = loginPage.getErrorMessage();
            Assert.assertFalse(errorText.isEmpty(),
                    "Error message text is empty for empty credentials");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Empty credentials test failed: " + e.getMessage());
        }
    }

    @Test(priority = 4, description = "Verify error message with empty username and valid password")
    public void verifyEmptyUsernameValidPassword() {
        try {
            String validPassword = ConfigReader.getProperty("valid.password");

            loginPage.doLogin("", validPassword);

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message is not displayed for empty username");

            String errorText = loginPage.getErrorMessage();
            Assert.assertFalse(errorText.isEmpty(),
                    "Error message text is empty for empty username");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Empty username test failed: " + e.getMessage());
        }
    }

    @Test(priority = 5, description = "Verify error message with valid username and empty password")
    public void verifyValidUsernameEmptyPassword() {
        try {
            String validUsername = ConfigReader.getProperty("valid.username");

            loginPage.doLogin(validUsername, "");

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message is not displayed for empty password");

            String errorText = loginPage.getErrorMessage();
            Assert.assertFalse(errorText.isEmpty(),
                    "Error message text is empty for empty password");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Empty password test failed: " + e.getMessage());
        }
    }

    @Test(priority = 6, description = "Verify user remains on login page after invalid login attempt")
    public void verifyUserRemainsOnLoginPageAfterInvalidLogin() {
        try {
            loginPage.doLogin("invalid@test.com", "InvalidPass123");

            String currentUrl = loginPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("login.salesforce.com"),
                    "User navigated away from login page after invalid login. URL: " + currentUrl);
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Remain on login page test failed: " + e.getMessage());
        }
    }
}
