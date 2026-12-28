package base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class BaseTest {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver(){
        return driver.get();
    }

    public void setUp(String url){
        WebDriver webDriver = new ChromeDriver();
        driver.set(webDriver);

        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        getDriver().get(url);
    }

    public void tearDown(){
        if(getDriver() != null) {
            getDriver().quit(); //close the browser
            driver.remove(); //clean the memory on ThreadLocal to prevent from leakage
        }
    }

}
