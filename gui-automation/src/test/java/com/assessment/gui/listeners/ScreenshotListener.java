package com.assessment.gui.listeners;

import com.assessment.gui.driver.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Saves a screenshot to target/screenshots when a test fails and links it in the TestNG report. */
public class ScreenshotListener implements ITestListener {

    private static final Path SCREENSHOT_DIR = Path.of("target", "screenshots");
    private static final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverFactory.getDriver();
        if (driver == null) {
            return;
        }
        try {
            Path source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath();
            Files.createDirectories(SCREENSHOT_DIR);
            String fileName = result.getMethod().getMethodName() + "_" + LocalDateTime.now().format(TIMESTAMP) + ".png";
            Path target = SCREENSHOT_DIR.resolve(fileName);
            Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
            Reporter.log("Screenshot: " + target.toAbsolutePath(), true);
        } catch (IOException e) {
            Reporter.log("Could not save screenshot: " + e.getMessage(), true);
        }
    }
}
