package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

/**
 * ExtentReportManager — Sets up and manages the HTML test report.
 * After tests run, open: test-output/ExtentReport.html
 */
public class ExtentReportManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter reporter = new ExtentSparkReporter(
                ConfigReader.get("report.path"));
            reporter.config().setTheme(Theme.DARK);
            reporter.config().setDocumentTitle("QA Automation Report");
            reporter.config().setReportName("Test Execution Results");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Framework", "Selenium + TestNG + Maven");
            extent.setSystemInfo("Browser",   ConfigReader.get("browser"));
            extent.setSystemInfo("Base URL",  ConfigReader.get("base.url"));
        }
        return extent;
    }

    public static ExtentTest getTest()            { return test.get(); }
    public static void       setTest(ExtentTest t){ test.set(t);       }
}
