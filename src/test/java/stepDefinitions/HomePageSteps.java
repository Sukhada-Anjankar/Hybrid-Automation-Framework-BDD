package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.HomePage;

public class HomePageSteps {

    HomePage homePage = new HomePage();

    @Given("User launches the Automation Exercise application")
    public void user_launches_the_automation_exercise_application() {
        // Browser is already launched by Hooks @Before
    }

    @Then("User should see the page title as {string}")
    public void user_should_see_the_page_title_as(String expectedTitle) {
        String actualTitle = homePage.getPageTitle();
        Assert.assertEquals(actualTitle, expectedTitle, "Home page title mismatch!");
    }

    @Then("User should see the website logo displayed")
    public void user_should_see_the_website_logo_displayed() {
        Assert.assertTrue(homePage.isLogoDisplayed(), "Website logo is not visible!");
    }
}
