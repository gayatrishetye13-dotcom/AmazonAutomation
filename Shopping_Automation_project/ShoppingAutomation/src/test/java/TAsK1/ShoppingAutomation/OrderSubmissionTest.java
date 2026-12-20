package TAsK1.ShoppingAutomation;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderSubmissionTest extends BaseTest {

    @Test
    public void submitOrder() {

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(30));

        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()='Purchase']")
            )
        ).click();

        System.out.println("Purchase button clicked!");

        Assert.assertTrue(
            wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".sweet-alert h2")
                )
            ).isDisplayed(),
            "Confirmation message not displayed"
        );

        System.out.println("Order submitted successfully!");
    }
}
