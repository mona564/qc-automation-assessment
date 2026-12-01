# GUI Test Automation – the-internet.herokuapp.com

## Overview
UI automation for two scenarios on https://the-internet.herokuapp.com/:

1. **File Upload**: upload a small image and verify the success header and the uploaded file name.
2. **Dynamic Loading – Example 2**: click Start, wait for loading to finish, and verify the text is `Hello World!`.

## Tech stack
Java 17 · Selenium WebDriver 4.54 (Selenium Manager) · TestNG 7.10 · Maven · Jackson (JSON test data)

## Project structure
```
gui-automation
├── pom.xml
├── testng.xml                         # Suite definition + screenshot listener
└── src
    ├── main/java/com/assessment/gui
    │   ├── config/ConfigReader.java   # Reads config.properties (overridable with -D)
    │   ├── driver/DriverFactory.java  # Creates/quits the browser (ThreadLocal)
    │   ├── pages/                     # Page Object Model
    │   │   ├── BasePage.java          # Shared actions + explicit waits
    │   │   ├── HomePage.java
    │   │   ├── FileUploadPage.java
    │   │   ├── UploadResultPage.java
    │   │   ├── DynamicLoadingPage.java
    │   │   └── DynamicLoadingExample2Page.java
    │   └── utils/                     # JsonDataReader, FileUtils
    └── test
        ├── java/com/assessment/gui
        │   ├── base/BaseTest.java     # Browser setup/teardown per test
        │   ├── data/                  # Test data records + TestNG DataProviders
        │   ├── listeners/ScreenshotListener.java
        │   └── tests/                 # FileUploadTest, DynamicLoadingTest
        └── resources
            ├── config.properties
            ├── testdata/gui-test-data.json
            └── files/test-image.png
```

## Design decisions
- **Page Object Model**: each page owns its locators (as constants) and actions. Tests contain no locators.
- **Fluent design**: page methods return the next page object, so a test reads like the user journey:
  `homePage.openFileUpload().uploadFile(path).submit()`.
- **BasePage**: every click, type, and read goes through one explicit wait, so synchronization is never duplicated. There are no `Thread.sleep` calls and no implicit waits.
- **DriverFactory**: the browser and headless mode come from config. Selenium Manager downloads the matching driver automatically.
- **Data-driven**: expected values and the file name live in JSON and are injected through TestNG `@DataProvider`. To run another data set, add a JSON row.
- **No hard-coded values**: the URL, browser, and timeout are in `config.properties`. The upload file path is resolved from the classpath, so it works on any OS.
- **Failure evidence**: `ScreenshotListener` saves a screenshot to `target/screenshots` when a test fails.

## How to run
```bash
# Full suite (testng.xml)
mvn clean test

# One test class
mvn clean test -Dtest=FileUploadTest

# One test method
mvn clean test -Dtest=DynamicLoadingTest#shouldDisplayTextAfterLoading

# Override config from the CLI
mvn clean test -Dbrowser=firefox -Dheadless=true
```
From IntelliJ: right-click `testng.xml` and choose **Run**.

## Reports
- TestNG HTML report: `target/surefire-reports/index.html` (or `emailable-report.html`)
- Screenshots of failed tests: `target/screenshots/`
