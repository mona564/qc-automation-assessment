package com.assessment.gui.tests;

import com.assessment.gui.base.BaseTest;
import com.assessment.gui.data.FileUploadData;
import com.assessment.gui.data.TestDataProviders;
import com.assessment.gui.pages.UploadResultPage;
import com.assessment.gui.utils.FileUtils;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FileUploadTest extends BaseTest {

    private static final String FILES_FOLDER = "files/";

    @Test(description = "Upload a small image and verify it was uploaded successfully",
          dataProvider = "fileUploadData", dataProviderClass = TestDataProviders.class)
    public void shouldUploadImageSuccessfully(FileUploadData data) {
        String filePath = FileUtils.getAbsolutePathFromResources(FILES_FOLDER + data.fileName());

        UploadResultPage resultPage = homePage
                .openFileUpload()
                .uploadFile(filePath)
                .submit();

        assertEquals(resultPage.getHeader(), data.expectedHeader(), "Upload success header");
        assertEquals(resultPage.getUploadedFileName(), data.fileName(), "Uploaded file name");
    }
}
