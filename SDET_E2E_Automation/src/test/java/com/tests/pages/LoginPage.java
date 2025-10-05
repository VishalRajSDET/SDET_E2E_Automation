package com.tests.pages;

import framework.utils.SeleniumUtils;
import framework.utils.Loggers;  // Your logger utility
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class LoginPage {

    private By username = By.id("user-name");
    private By password = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("[data-test=error]");

    private final SeleniumUtils seleniumUtils;

    public LoginPage(WebDriver driver, Duration timeout) {
        this.seleniumUtils = new SeleniumUtils(driver, timeout);
        Loggers.info("LoginPage initialized with driver and timeout:" + timeout);
    }

    public LoginPage enterUsername(String user) {
        Loggers.info("Entering username:" + user);
        seleniumUtils.enterText(username, user);
        return this;
    }

    public LoginPage enterPassword(String pass) {
        Loggers.info("Entering password: " + pass);
        seleniumUtils.enterText(password, pass);
        return this;
    }

    public LoginPage clickOnLoginButton() {
        Loggers.info("Clicking on login button");
        seleniumUtils.click(loginButton);
        return this;
    }

    public String getMessage() {
        String message = seleniumUtils.getText(errorMessage);
        Loggers.info("Captured error message:" + message);
        return message;
    }
}
