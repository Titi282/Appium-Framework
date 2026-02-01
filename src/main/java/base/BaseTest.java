package base;

import drivers.DriverFactory;
import drivers.DriverManager;
import drivers.DriverManagerFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import reports.ExtentReportManager;
import utils.ConfigManager;

import java.lang.reflect.Method;

public class BaseTest {

    protected final Logger LOG = LogManager.getLogger(getClass());

    @BeforeSuite
    public void beforeSuite() {
        ExtentReportManager.initializeExtentReports(); // khoi tao extentreport manager
        ConfigManager.loadProperties();
    }
    
    @BeforeTest
    public void setup() throws Exception {
        LOG.info("Setup executed...");
        String platform = ConfigManager.getProperty("platform");
        DriverManager driverManager = DriverManagerFactory.getDriverManager(platform);
        driverManager.createDriver();
        WebDriver driver = driverManager.getDriver();
        DriverFactory.setDriver(driver);
    }

    @BeforeMethod
    public void beforeMethod(Method method) {
        ExtentReportManager.createTest(method.getName());
    }

    @AfterMethod
    public void afterMethod(ITestResult result) {
        LOG.info("Test completed");
        if(result.getStatus() == ITestResult.FAILURE) {
            ExtentReportManager.captureScreenshot(DriverFactory.getDriver(), result.getMethod().getMethodName());
            ExtentReportManager.fail(result.getThrowable().toString());
        }
    }

    @AfterTest
    public void teardown() {
        LOG.info("Teardown executed...");
        WebDriver driver = DriverFactory.getDriver();
        if(driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void afterSuite() {
        ExtentReportManager.flushReports(); // tong ket report
    }
}
