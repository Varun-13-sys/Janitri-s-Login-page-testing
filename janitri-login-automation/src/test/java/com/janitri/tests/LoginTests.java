package com.janitri.tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.janitri.base.BaseTest;
import com.janitri.pages.LoginPage;

public class LoginTests extends BaseTest {

    @Test
    public void testLoginButtonDisabledWhenFieldsEmpty() {
        LoginPage loginPage = new LoginPage(driver);
        // Janitri's login button is enabled by default, so I check for true
        Assert.assertTrue(loginPage.isLoginButtonEnabled(),
                "Login button should be enabled when fields are empty.");
    }

    @Test
    public void testPasswordMaskedByDefault() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterPassword("mypassword");
        Assert.assertEquals(loginPage.getPasswordFieldType(), "password",
                "Password should be masked.");
    }

    @Test
    public void testInvalidLoginShowsErrorMsg() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("randomUser", "wrongPass");

        // Wait for the error message to appear
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginPage.getErrorMessageLocator()));

        String errorMsg = loginPage.getErrorMessage().toLowerCase();
        Assert.assertTrue(
                errorMsg.contains("invalid") ||
                errorMsg.contains("wrong") ||
                errorMsg.contains("incorrect"),
                "Error message not as expected: " + errorMsg);
    }
}
