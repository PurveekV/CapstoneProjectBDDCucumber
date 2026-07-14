package stepDefinitions;

import com.practo.utils.ConfigReader;
import com.practo.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {
    private static final Logger logger = LogManager.getLogger(Hooks.class);

    @Before
    public void setup() {
        logger.info("================ START OF SCENARIO ================");
        logger.info("Initializing the browser via DriverFactory...");

        // Starts up your chrome instance globally for this scenario
        DriverFactory.createDriver("chrome", false);
    }
    @Given("The user is on the Home Page")
    public void practoHomePage(){
        String url = ConfigReader.getProperty("baseUrl");
        DriverFactory.getDriver().get(url);
    }

    @After
    public void tearDown(Scenario scenario) throws InterruptedException {
        WebDriver driver = DriverFactory.getDriver();

        // Check if the current Gherkin scenario failed
        if (scenario.isFailed() && driver != null) {
            logger.error("Scenario failed: '" + scenario.getName() + "'. Capturing screenshot...");
            try {
                // Take a screenshot as raw bytes
                final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

                // Embed the screenshot directly into the Cucumber Scenario context.
                // The Extent Adapter will intercept this and attach it automatically underneath the failed step!
                scenario.attach(screenshot, "image/png", "Failed_Step_Screenshot");
                logger.info("Screenshot successfully embedded into Extent Report.");
            } catch (Exception e) {
                logger.error("Failed to capture screenshot: " + e.getMessage());
            }
        }

        logger.info("Tearing down the browser session...");
        Thread.sleep(1000); // Visual buffer to observe final state
        DriverFactory.quitDriver();
        logger.info("================ END OF SCENARIO ================");
    }
}