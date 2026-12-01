package com.assessment.api.base;

import com.assessment.api.config.ConfigReader;
import com.assessment.api.services.BooksService;
import org.testng.annotations.BeforeClass;

/** Shared setup for API tests: service instances and common thresholds. */
public abstract class BaseApiTest {

    protected BooksService booksService;
    protected long maxResponseTimeMs;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        booksService = new BooksService();
        maxResponseTimeMs = ConfigReader.getMaxResponseTimeMs();
    }
}
