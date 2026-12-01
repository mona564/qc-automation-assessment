package com.assessment.gui.tests;

import com.assessment.gui.base.BaseTest;
import com.assessment.gui.data.DynamicLoadingData;
import com.assessment.gui.data.TestDataProviders;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class DynamicLoadingTest extends BaseTest {

    @Test(description = "Example 2: element rendered after loading shows the expected text",
          dataProvider = "dynamicLoadingData", dataProviderClass = TestDataProviders.class)
    public void shouldDisplayTextAfterLoading(DynamicLoadingData data) {
        String actualText = homePage
                .openDynamicLoading()
                .openExample2()
                .start()
                .waitForLoadingToFinish()
                .getFinishText();

        assertEquals(actualText, data.expectedText(), "Text displayed after loading");
    }
}
