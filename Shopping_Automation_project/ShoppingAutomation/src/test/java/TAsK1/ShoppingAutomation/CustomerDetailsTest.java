package TAsK1.ShoppingAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CustomerDetailsTest extends BaseTest {

    @Test
    public void verifyCustomerDetails() {

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(30));

        // Open Place Order form
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()='Place Order']")
            )
        ).click();

        // Fill customer details
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("name")
            )
        ).sendKeys("Test User");

        driver.findElement(By.id("country")).sendKeys("India");
        driver.findElement(By.id("city")).sendKeys("Mumbai");
        driver.findElement(By.id("card")).sendKeys("1234567890123456");
        driver.findElement(By.id("month")).sendKeys("12");
        driver.findElement(By.id("year")).sendKeys("2027");

        Assert.assertEquals(
            driver.findElement(By.id("name")).getAttribute("value"),
            "Test User"
        );

        System.out.println("Customer details filled successfully!");
    }
}
