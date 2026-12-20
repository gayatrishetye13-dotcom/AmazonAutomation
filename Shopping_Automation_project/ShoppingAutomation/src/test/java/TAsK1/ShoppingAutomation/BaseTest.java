package TAsK1.ShoppingAutomation;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    protected static WebDriver driver;

    @BeforeSuite
    public void setUp() {

        ChromeOptions options = new ChromeOptions();

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        driver.get("https://www.demoblaze.com/");

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(30));

        wait.until(
            ExpectedConditions.titleContains("STORE")
        );

        System.out.println("Browser opened successfully!");
        System.out.println("Website Title: " + driver.getTitle());
    }

    @AfterSuite
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            System.out.println("All tests completed!");
            System.out.println("Browser closed successfully!");
        }
    }
}
