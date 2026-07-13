package stepDefinitions;

import com.practo.pages.HomePage;
import com.practo.pages.CorporateFormPage;
import com.practo.utils.ConfigReader;
import com.practo.utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class InvalidFormDetailsTest {

    private static final Logger logger = LogManager.getLogger(InvalidFormDetailsTest.class);
    private HomePage homePage;
    private CorporateFormPage formPage;

    @Given("The user is on the Home Page")
    public void theUserIsOnTheHomePage() {
        String url = ConfigReader.getProperty("baseUrl");
        logger.info("BDD Step: Navigating to Practo URL: " + url);
        DriverFactory.getDriver().get(url);
        homePage = new HomePage();
    }

    @When("The user navigates to the Corporate Form Page")
    public void theUserIsOnTheFormPage() {
        logger.info("BDD Step: Navigating to Corporate Wellness Page");
        homePage.goToCoporatePage();
        formPage = new CorporateFormPage(); // Initialize the form page object
    }

    @When("The user fills the form with invalid details")
    public void fillFormWithInvalidDetails() {
        logger.info("BDD Step: Entering invalid form details");
        // The phone number does not compile to form requirements
        formPage.fillInvalidForm("Tom", "Jobs ltd", "tom@example.com", "123456789", "<500", "Taking a demo");
    }

    @Then("The user should see a validation error message")
    public void verifyValidationErrors() {
        logger.info("BDD Step: Verifying error displays and button state");

        Assert.assertTrue(formPage.alertBox(), "BUG: The alert box has not appeared for invalid details!");

        WebDriver driver = DriverFactory.getDriver();
        WebElement submitBtn = formPage.getScheduleButton();
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        boolean isBtnDisabled = shortWait.until(ExpectedConditions.attributeToBeNotEmpty(submitBtn, "disabled"));
        Assert.assertTrue(isBtnDisabled, "BUG: The schedule demo button is still active despite invalid details!");
    }
}