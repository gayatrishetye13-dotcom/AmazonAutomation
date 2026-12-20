package TAsK1.ShoppingAutomation;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingConfirmationTest extends BaseTest {

    @Test
    public void verifyBookingConfirmation() {

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(30));

        String confirmation = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".sweet-alert h2")
            )
        ).getText();

        System.out.println(
            "Order Confirmation: " + confirmation
        );

        Assert.assertEquals(
            confirmation,
            "Thank you for your purchase!"
        );

        // Close confirmation popup
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()='OK']")
            )
        ).click();

        System.out.println("Booking confirmation verified!");
    }
}
