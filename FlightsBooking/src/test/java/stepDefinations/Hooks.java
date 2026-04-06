package stepDefinations;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import requirements.DriverFactory;

public class Hooks {

    public static WebDriver driver;
    public static ExtentReports extent;
    public static ExtentTest test;

    @Before
    public void setup(Scenario scenario) throws Exception {

        // 🔥 Report
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/report.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);

        test = extent.createTest(scenario.getName());

        // 🔥 Driver init
        DriverFactory df = new DriverFactory();
        driver = df.openBrowser();
    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            test.fail("Test Failed");
        } else {
            test.pass("Test Passed");
        }

        driver.quit();
        extent.flush();
    }
}