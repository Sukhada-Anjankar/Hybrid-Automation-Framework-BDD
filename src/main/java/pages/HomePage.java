package pages;

import base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    private WebDriver driver;

    // 1. @FindBy Annotations
    @FindBy(xpath = "//img[@alt='Website for automation practice']")
    private WebElement logoImage;

    @FindBy(xpath = "//a[contains(text(),'Signup / Login')]")
    private WebElement signupLoginLink;

    // 2. Constructor with PageFactory.initElements
    public HomePage() {
        this.driver = BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    // 3. Page Actions
    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isLogoDisplayed() {
        return logoImage.isDisplayed();
    }

    public void clickSignupLogin() {
        signupLoginLink.click();
    }
}
