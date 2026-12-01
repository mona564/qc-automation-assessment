package com.assessment.gui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** The "Dynamic Loading" page listing the two examples. */
public class DynamicLoadingPage extends BasePage {

    private static final By EXAMPLE_2_LINK = By.partialLinkText("Example 2");

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    public DynamicLoadingExample2Page openExample2() {
        click(EXAMPLE_2_LINK);
        return new DynamicLoadingExample2Page(driver);
    }
}
