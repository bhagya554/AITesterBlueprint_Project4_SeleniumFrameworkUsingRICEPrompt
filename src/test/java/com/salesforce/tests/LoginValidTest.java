package com.salesforce.tests;

import com.salesforce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginValidTest extends BaseTest {

    @Test
    public void testValidLogin() {
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterUsername("valid_user@example.com");
            loginPage.enterPassword("valid_password123");
            loginPage.clickRememberMe();
            loginPage.clickLogin();
            // In a real scenario, we would verify landing on home page
            Assert.assertTrue(driver.getCurrentUrl().contains("lightning"),
                    "Login failed or didn't redirect to lightning!");
        } catch (Exception e) {
            Assert.fail("Valid login test failed: " + e.getMessage());
        }
    }
}
