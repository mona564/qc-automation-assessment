# Senior Software QC Automation Assessment

This repository contains two independent Maven projects:

| Project | Tech stack | Application under test |
|---|---|---|
| [gui-automation](gui-automation/README.md) | Java 17, Selenium WebDriver 4, TestNG, Maven | https://the-internet.herokuapp.com/ |
| [api-automation](api-automation/README.md) | Java 17, REST Assured 5, TestNG, Maven | FakeRESTApi Books (https://fakerestapi.azurewebsites.net) |

## Quick start

```bash
cd gui-automation && mvn clean test
cd ../api-automation && mvn clean test
```

Prerequisites: JDK 17+, Maven 3.8+, and an installed Chrome, Firefox, or Edge browser (GUI project only).
See each project's README for details.
