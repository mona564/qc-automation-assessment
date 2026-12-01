package com.assessment.gui.data;

import com.assessment.gui.utils.JsonDataReader;
import org.testng.annotations.DataProvider;

/** TestNG data providers backed by testdata/gui-test-data.json. Add a JSON row = add a test run. */
public final class TestDataProviders {

    private static final String DATA_FILE = "testdata/gui-test-data.json";

    private TestDataProviders() {
    }

    @DataProvider(name = "fileUploadData")
    public static Object[][] fileUploadData() {
        return toRows(JsonDataReader.readList(DATA_FILE, "fileUpload", FileUploadData.class).toArray());
    }

    @DataProvider(name = "dynamicLoadingData")
    public static Object[][] dynamicLoadingData() {
        return toRows(JsonDataReader.readList(DATA_FILE, "dynamicLoading", DynamicLoadingData.class).toArray());
    }

    private static Object[][] toRows(Object[] items) {
        Object[][] rows = new Object[items.length][1];
        for (int i = 0; i < items.length; i++) {
            rows[i][0] = items[i];
        }
        return rows;
    }
}
