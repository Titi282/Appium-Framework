package hooks;

import drivers.DriverFactory;
import drivers.DriverManager;
import drivers.DriverManagerFactory;
import io.cucumber.java.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.ConfigManager;

public class Hooks {

    private static final Logger logger = LogManager.getLogger(Hooks.class);

    @BeforeAll
    public static void beforeAll() throws Exception {
        ConfigManager.loadProperties();
        String platform = ConfigManager.getProperty("platform");
        DriverManager driverManager = DriverManagerFactory.getDriverManager(platform);
        driverManager.createDriver();
        WebDriver driver = driverManager.getDriver();
        DriverFactory.setDriver(driver);
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        logger.info("Scenario: " + scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        logger.info("Finished: Scenario - " + scenario.getName());
        //them Step clean up
        WebDriver driver = DriverFactory.getDriver();
        if (driver != null) {
            if (scenario.isFailed()) {
                //capture screenshot
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
            }
        }
    }

    @AfterAll
    public static void afterAll() {
        WebDriver driver = DriverFactory.getDriver();
        if(driver != null) {
            driver.quit();
        }
    }
}
