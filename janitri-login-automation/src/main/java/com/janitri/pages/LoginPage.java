package com.janitri.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    // Locators by inspecting (update if actual ones are different)
    private By userIdField = By.id("formEmail"); 
    private By passwordField = By.id("formPassword");
    private By loginButton = By.cssSelector(".login-button");
    private By eyeIcon = By.cssSelector(".password-visible");
    
    // Updated locator for error message (should be text element, not image)
    // Change to the actual CSS/XPath from Inspect Element after failed login
    private By errorMessage = By.cssSelector(".error-message, .normal-text");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUserId(String userId) {
        driver.findElement(userIdField).sendKeys(userId);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginButton).isEnabled();
    }

    public void clickEyeIcon() {
        driver.findElement(eyeIcon).click();
    }

    public String getPasswordFieldType() {
        return driver.findElement(passwordField).getAttribute("type");
    }

    public By getErrorMessageLocator() {
        return errorMessage;
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public void login(String userId, String password) {
        enterUserId(userId);
        enterPassword(password);
        clickLogin();
    }
}
