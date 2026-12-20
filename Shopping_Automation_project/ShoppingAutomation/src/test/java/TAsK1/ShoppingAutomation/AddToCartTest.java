package TAsK1.ShoppingAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test
    public void addProductToCart() {

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(30));

        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.linkText("Add to cart")
            )
        ).click();

        wait.until(ExpectedConditions.alertIsPresent());

        String message = driver.switchTo().alert().getText();

        System.out.println("Alert: " + message);

        Assert.assertTrue(
            message.contains("Product added"),
            "Product was not added"
        );

        driver.switchTo().alert().accept();

        System.out.println("Product added successfully!");
    }
}
