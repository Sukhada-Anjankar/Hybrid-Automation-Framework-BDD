package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;

public class HomePageTest extends BaseTest{
    HomePage homePage;

    @BeforeMethod
    public void launchApp() {
        setUp("https://automationexercise.com");
        homePage = new HomePage();
    }

    @Test
    public void verifyHomePageTitleAndLogo() {
        String actualTitle = homePage.getPageTitle();
        Assert.assertEquals(actualTitle, "Automation Exercise", "Home page title mismatch!");
        Assert.assertTrue(homePage.isLogoDisplayed(), "Home page logo is not visible!");
    }

    @AfterMethod
    public void closeApp() {
        tearDown();
    }
}
