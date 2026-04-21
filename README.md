# Automation Framework

End-to-end test automation framework — Selenium 4, Java 11, TestNG 7, Maven, REST Assured.

## Tech Stack

| Tool           | Version | Purpose                        |
|----------------|---------|--------------------------------|
| Selenium       | 4.18.1  | Browser UI automation          |
| TestNG         | 7.8.0   | Test runner & annotations      |
| REST Assured   | 5.4.0   | API testing                    |
| Extent Reports | 5.0.9   | HTML test reports              |
| Maven          | 3.8+    | Build & dependency management  |

## Project Structure

```
src/test/java/
  base/      BaseTest.java          — browser setup/teardown, reporting
  pages/     LoginPage.java         — Page Object Model classes
             HomePage.java
  tests/     LoginTest.java         — UI test cases
  api/       ApiTest.java           — REST Assured API tests
  utils/     DriverFactory.java     — ThreadLocal WebDriver
             ConfigReader.java      — reads config.properties
             ExtentReportManager.java
src/test/resources/
  config.properties                 — URL, browser, credentials
testng.xml                          — test suite + parallel config
pom.xml                             — Maven dependencies
```

## How to Run

```bash
# Run all tests
mvn clean test

# Run only UI tests
mvn clean test -Dtest=LoginTest

# Run only API tests
mvn clean test -Dtest=ApiTest

# Run headless (no browser window)
# Uncomment the --headless line in DriverFactory.java first
mvn clean test
```

## Test Report

After running, open in browser:
```
test-output/ExtentReport.html
```

## Features

- Page Object Model (POM) design pattern
- ThreadLocal WebDriver for parallel test safety
- Parallel execution — UI + API tests run simultaneously
- Data-driven tests with TestNG @DataProvider
- Automatic HTML report with pass/fail status
- Config-driven — change browser/URL in one file
