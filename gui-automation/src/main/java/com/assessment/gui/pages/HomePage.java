package com.assessment.gui.pages;

import com.assessment.gui.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Landing page of the-internet.herokuapp.com. Entry point of every test. */
public class HomePage extends BasePage {

    private static final By FILE_UPLOAD_LINK = By.linkText("File Upload");
    private static final By DYNAMIC_LOADING_LINK = By.linkText("Dynamic Loading");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(ConfigReader.getBaseUrl());
        return this;
    }

    public FileUploadPage openFileUpload() {
        click(FILE_UPLOAD_LINK);
        return new FileUploadPage(driver);
    }

    public DynamicLoadingPage openDynamicLoading() {
        click(DYNAMIC_LOADING_LINK);
        return new DynamicLoadingPage(driver);
    }
}
