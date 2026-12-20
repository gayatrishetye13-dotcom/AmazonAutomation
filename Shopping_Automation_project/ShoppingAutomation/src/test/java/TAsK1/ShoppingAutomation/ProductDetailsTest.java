package TAsK1.ShoppingAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductDetailsTest extends BaseTest {

    @Test
    public void verifyProductDetails() {

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement product = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("#tbodyid .card-title a")
            )
        );

        product.click();

        WebElement title = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#tbodyid h2")
            )
        );

        Assert.assertTrue(title.isDisplayed());

        System.out.println("Product Details Page Opened!");
        System.out.println("Product Name: " + title.getText());
    }
}
