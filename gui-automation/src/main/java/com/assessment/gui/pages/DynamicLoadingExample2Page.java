package com.assessment.gui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Example 2: the result element does not exist in the DOM until loading finishes,
 * so we wait for the loader to disappear and then for the text to become visible.
 */
public class DynamicLoadingExample2Page extends BasePage {

    private static final By START_BUTTON = By.cssSelector("#start button");
    private static final By LOADING_INDICATOR = By.id("loading");
    private static final By FINISH_TEXT = By.cssSelector("#finish h4");

    public DynamicLoadingExample2Page(WebDriver driver) {
        super(driver);
    }

    public DynamicLoadingExample2Page start() {
        click(START_BUTTON);
        return this;
    }

    public DynamicLoadingExample2Page waitForLoadingToFinish() {
        waitForInvisibility(LOADING_INDICATOR);
        return this;
    }

    public String getFinishText() {
        return getText(FINISH_TEXT);
    }
}
