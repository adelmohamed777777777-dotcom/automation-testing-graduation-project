package com.orangehrm.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class LoginPage extends BasePage {

    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By errorAlert = By.cssSelector(".oxd-alert-content-text");
    private final By fieldErrors = By.cssSelector(".oxd-input-field-error-message");

    public LoginPage(WebDriver driver) {
        super(driver);
        waitVisible(usernameInput);
    }

    @Step("Log in with username '{0}'")
    public void login(String username, String password) {
        log.info("Logging in as '{}'", username);
        enterCredentials(username, password);
        clickLogin();
    }

    @Step("Enter credentials (username: '{0}')")
    public void enterCredentials(String username, String password) {
        if (username != null && !username.isEmpty()) {
            type(usernameInput, username);
        }
        if (password != null && !password.isEmpty()) {
            type(passwordInput, password);
        }
    }

    @Step("Click the Login button")
    public void clickLogin() {
        click(loginButton);
    }

    @Step("Read the login error message")
    public String getErrorMessage() {
        return getText(errorAlert);
    }

    @Step("Read the 'Required' validation messages")
    public List<String> getRequiredMessages() {
        wait.until(d -> d.findElements(fieldErrors).size() >= 2);
        return getTexts(fieldErrors);
    }
}
