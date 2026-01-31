package com.salesforce.tests;

import com.salesforce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginInvalidTest extends BaseTest {

    @Test
    public void testInvalidLogin() {
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterUsername("invalid_user@test.com");
            loginPage.enterPassword("wrongpassword");
            loginPage.clickLogin();
            String error = loginPage.getErrorMessage();
            Assert.assertTrue(error.contains("Please check your username and password"), "Error message mismatch!");
        } catch (Exception e) {
            Assert.fail("Invalid login test failed: " + e.getMessage());
        }
    }
}
