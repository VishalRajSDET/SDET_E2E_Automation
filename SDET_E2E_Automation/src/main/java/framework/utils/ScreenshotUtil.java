package framework.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static framework.base.DriverFactory.getDriver;
import io.qameta.allure.Allure;

public class ScreenshotUtil {

    // Save screenshot to disk (existing)
    public static void takeScreenshot(String stepName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) getDriver();
            File source = ts.getScreenshotAs(OutputType.FILE);

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = stepName + "_" + timestamp + ".png";

            File dest = new File(System.getProperty("user.dir") + "/screenshots/" + fileName);
            FileUtils.copyFile(source, dest);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Return screenshot as byte[] for Allure
    public static byte[] takeScreenshotAsBytes() {
        return ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BYTES);
    }

    // Attach screenshot to Allure report
    public static void attachScreenshotToAllure(String stepName) {
        byte[] screenshot = takeScreenshotAsBytes();
        Allure.addAttachment(stepName, new ByteArrayInputStream(screenshot));
    }
}
