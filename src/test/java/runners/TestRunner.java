package runners;

import hooks.Hooks;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.PickleWrapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepDefinitions", "hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber-html-report",
                "json:target/cucumber-reports/cucumber.json",
                "junit:target/cucumber-reports/cucumber.xml",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "hooks.StepDetails"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    private static final Logger logger = LogManager.getLogger(TestRunner.class);

    @Override
    @DataProvider
    public Object[][] scenarios() {
        // Lấy tags từ system property
        String tags = System.getProperty("cucumber.filter.tags");
        logger.info("tags: " + tags);
        Object[][] allScenarios = super.scenarios();

        if (tags == null || tags.trim().isEmpty()) {
            logger.info("No tag filter found. Running all " + allScenarios.length + " scenarios.");
            return allScenarios;
        }

        logger.info("Filtering scenarios with tags: " + tags);

        // Chuyển tags sang dạng lọc đơn giản (vd: @Smoke hoặc @Regression)
        String normalizedTag = tags.trim().replace("@", "").toLowerCase();

        // Lọc theo tag
        java.util.List<Object[]> filtered = new java.util.ArrayList<>();
        for (Object[] scenario : allScenarios) {
            PickleWrapper pickle = (PickleWrapper) scenario[0];
            boolean hasTag = pickle.getPickle().getTags().stream()
                    .anyMatch(t -> t.replace("@", "").toLowerCase().contains(normalizedTag));

            if (hasTag) {
                logger.info("Scenario: " + scenario + " Tags: " + pickle.getPickle().getTags());
                filtered.add(scenario);
            }
        }

        logger.info("Found " + filtered.size() + " matching scenarios (from " + allScenarios.length + ")");
        return filtered.toArray(new Object[0][]);
    }
}
