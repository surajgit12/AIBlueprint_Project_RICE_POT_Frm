package com.salesforce.qa.tests;

import com.salesforce.qa.base.BaseTest;
import com.salesforce.qa.pages.LoginPage;
import com.salesforce.qa.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ValidLoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void initPage() {
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1, description = "Verify login page is displayed with all elements")
    public void verifyLoginPageIsDisplayed() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                    "Login page is not displayed with all required elements");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Login page verification failed: " + e.getMessage());
        }
    }

    @Test(priority = 2, description = "Verify page title of Salesforce login page")
    public void verifyLoginPageTitle() {
        try {
            String actualTitle = loginPage.getPageTitle();
            Assert.assertTrue(actualTitle.contains("Login") || actualTitle.contains("Salesforce"),
                    "Page title does not contain expected text. Actual: " + actualTitle);
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Page title verification failed: " + e.getMessage());
        }
    }

    @Test(priority = 3, description = "Verify valid login with correct credentials")
    public void verifyValidLogin() {
        try {
            String validUsername = ConfigReader.getProperty("valid.username");
            String validPassword = ConfigReader.getProperty("valid.password");

            loginPage.doLogin(validUsername, validPassword);

            String currentUrl = loginPage.getCurrentUrl();
            Assert.assertFalse(currentUrl.contains("login.salesforce.com"),
                    "Login failed — still on login page. URL: " + currentUrl);
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Valid login test failed: " + e.getMessage());
        }
    }

    @Test(priority = 4, description = "Verify Remember Me checkbox functionality")
    public void verifyRememberMeCheckbox() {
        try {
            loginPage.clickRememberMe();
            Assert.assertTrue(loginPage.isRememberMeSelected(),
                    "Remember Me checkbox is not selected after clicking");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Remember Me checkbox test failed: " + e.getMessage());
        }
    }
}
