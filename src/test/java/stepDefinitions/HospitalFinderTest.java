package stepDefinitions;

import com.practo.pages.HomePage;
import com.practo.utils.ConfigReader;
import com.practo.utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import java.util.List;

public class HospitalFinderTest {
    private static final Logger logger = LogManager.getLogger(HospitalFinderTest.class);
    private HomePage homePage;

    @Given("The user is on the Home Page")
    public void practoHomePage() {
        String url = ConfigReader.getProperty("baseUrl");
        logger.info("BDD Step: Navigating to Practo URL: " + url);
        DriverFactory.getDriver().get(url);
        homePage = new HomePage();
    }

    @Then("the page title should contain \"Practo\"")
    public void verifyPageTitle() {
        String actualTitle = DriverFactory.getDriver().getTitle();
        Assert.assertTrue(actualTitle.contains("Practo"));
    }

    @When("The user enters Bangalore and searches for hospitals")
    public void searchForHospitalsInCity() {
        logger.info("BDD Step: Initiating City and Hospital Keywords Search Flow");
        homePage.searchCity("Bangalore");
        homePage.searchHospital("Hospital");
    }

    @When("The user is on the hospital list page")
    public void verifyHospitalListPage() {
        logger.info("BDD Step: Confirming redirection out of Home Page context");
        Assert.assertFalse(homePage.isDisplayed(), "User was unexpectedly stuck on the Home Page landing screen!");
    }

    @Then("The user will get a list of the filtered hospitals")
    public void retrieveFilteredHospitals() {
        logger.info("BDD Step: Extracting multi-tab filtered data rows...");
        List<String> filteredHospitalsList = homePage.getFilteredHospitals();

        logger.info("BDD Step Completion: Final captured lists match -> " + filteredHospitalsList);

        Assert.assertFalse(filteredHospitalsList.isEmpty(),
                "Search loop finished but zero hospitals matched the rating, timing, and parking rules!");
    }
}