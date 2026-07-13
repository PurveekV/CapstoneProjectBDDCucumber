package stepDefinitions;

import com.practo.pages.DiagnosticPage;
import com.practo.pages.HomePage;
import com.practo.utils.ConfigReader;
import com.practo.utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class DiagnosticPageTest {
    private static final Logger logger = LogManager.getLogger(DiagnosticPageTest.class);


     @Given("The user is on the Home Page")
    public void practoHomePage(){
         String url = ConfigReader.getProperty("baseUrl");
         DriverFactory.getDriver().get(url);
     }

     @When("The user navigates to the Diagnostic Page")
    public void navigateToLabTests(){
         HomePage homePage = new HomePage();
         homePage.goToDiagnosticsPage();
     }

     @When("The user is on Diagnostic Page")
     @Then("the user should see the top cities")
    public void getTopCities(){
         DiagnosticPage diagnosticPage = new DiagnosticPage();

         if (!diagnosticPage.viewTopCities()){
             diagnosticPage.openTopCitiesWrapper();
         }

         List<String> topCities = diagnosticPage.getAllTopCities();
         System.out.println("Top Cities from UI: " + topCities);
     }

}
