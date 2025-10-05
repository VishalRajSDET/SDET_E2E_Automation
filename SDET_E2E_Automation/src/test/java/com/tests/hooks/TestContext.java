package com.tests.hooks;

import com.tests.pages.LoginPage;
import framework.base.DriverFactory;
import framework.utils.Loggers;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class TestContext {

    private final WebDriver driver;
    private final Duration timeout;

    // Constructor initializes WebDriver & default timeout
    public TestContext() {
        this.driver = DriverFactory.getDriver();
        this.timeout = Duration.ofSeconds(10);
        Loggers.debug("TestContext initialized with driver: " + driver + " and timeout: " + timeout.getSeconds() + "s");
    }

    // Getter for LoginPage
    public LoginPage getLoginPage() {
        Loggers.debug("Providing LoginPage instance");
        return new LoginPage(driver, timeout);
    }

    // In future, you can add more page getters
    // public DashboardPage getDashboardPage() { ... }
    // public CartPage getCartPage() { ... }
}
