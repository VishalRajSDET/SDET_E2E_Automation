package framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SeleniumUtils {

    private final WebDriver driver;

    // We now just store the default timeout value, not the WebDriverWait object
    private final Duration defaultTimeout;

    public SeleniumUtils(WebDriver driver, Duration timeout) {
        this.driver = driver;
        this.defaultTimeout = timeout;
    }

    public WebElement waitForElementToVisible(By element) {
        WebDriverWait wait = new WebDriverWait(driver, defaultTimeout);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(element));
    }

    public WebElement waitForElementToBeClickable(By element) {
        WebDriverWait wait = new WebDriverWait(driver, defaultTimeout);
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public SeleniumUtils click(By element) {
        Loggers.info("Clicking on element: " + element.toString());
        waitForElementToBeClickable(element).click();
        return this;
    }

    public SeleniumUtils enterText(By element, String text) {
        Loggers.info("Entering text '" + text + "' into element: " + element.toString());
        WebElement webElement = waitForElementToVisible(element);
        webElement.clear();
        webElement.sendKeys(text);
        return this;
    }

    public String getText(By element){
        Loggers.info("fetching text on "+ element.toString());
        WebElement webElement=waitForElementToVisible(element);
        return webElement.getText();
    }

}
