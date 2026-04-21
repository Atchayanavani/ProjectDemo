package base;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;
import utils.DriverFactory;
import utils.ExtentReportManager;

import java.lang.reflect.Method;

/**
 * BaseTest — All test classes extend this.
 * Handles: browser launch, navigation, report logging, browser close.
 */
public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp(Method method) {
        // Create a report entry for this test
        ExtentTest extTest = ExtentReportManager.getInstance()
            .createTest(method.getName());
        ExtentReportManager.setTest(extTest);

        // Launch browser and open base URL
        driver = DriverFactory.initDriver(ConfigReader.get("browser"));
        driver.get(ConfigReader.get("base.url"));

        ExtentReportManager.getTest().log(Status.INFO,
            "Browser launched. URL: " + ConfigReader.get("base.url"));
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        // Log PASS / FAIL to report
        if (result.getStatus() == ITestResult.FAILURE) {
            ExtentReportManager.getTest().log(Status.FAIL,
                "TEST FAILED: " + result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            ExtentReportManager.getTest().log(Status.PASS, "TEST PASSED");
        } else {
            ExtentReportManager.getTest().log(Status.SKIP, "TEST SKIPPED");
        }

        DriverFactory.quitDriver();
    }

    @AfterSuite
    public void generateReport() {
        ExtentReportManager.getInstance().flush();
        System.out.println("\n✅ Report generated: test-output/ExtentReport.html\n");
    }
}
