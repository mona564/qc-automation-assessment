package com.assessment.gui.base;

import com.assessment.gui.driver.DriverFactory;
import com.assessment.gui.pages.HomePage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/** Opens a fresh browser before each test and closes it after, so tests are independent. */
public abstract class BaseTest {

    protected HomePage homePage;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initDriver();
        homePage = new HomePage(DriverFactory.getDriver()).open();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
