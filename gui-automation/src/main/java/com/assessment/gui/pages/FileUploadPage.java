package com.assessment.gui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** The "File Upload" page: choose a file and submit it. */
public class FileUploadPage extends BasePage {

    private static final By FILE_INPUT = By.id("file-upload");
    private static final By UPLOAD_BUTTON = By.id("file-submit");

    public FileUploadPage(WebDriver driver) {
        super(driver);
    }

    /** Selenium uploads by sending the absolute file path to the input[type=file]. */
    public FileUploadPage uploadFile(String absoluteFilePath) {
        type(FILE_INPUT, absoluteFilePath);
        return this;
    }

    public UploadResultPage submit() {
        click(UPLOAD_BUTTON);
        return new UploadResultPage(driver);
    }
}
