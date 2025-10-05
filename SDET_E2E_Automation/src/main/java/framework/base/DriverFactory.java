package framework.base;

import framework.utils.Loggers;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver(String browser) {
        browser = browser.toLowerCase();
        Loggers.info("Initializing WebDriver for browser: " + browser);

        switch (browser) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver.set(new ChromeDriver());
                Loggers.info("ChromeDriver launched successfully.");
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver.set(new FirefoxDriver());
                Loggers.info("FirefoxDriver launched successfully.");
                break;

            default:
                throw new RuntimeException("Browser not supported: " + browser);
        }

        getDriver().manage().window().maximize();
        Loggers.info(browser + " browser window maximized.");
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            Loggers.info("Closing browser: " + driver.get());
            driver.get().quit();
            driver.remove();
            Loggers.info("WebDriver session ended and removed from ThreadLocal.");
        }
    }
}
