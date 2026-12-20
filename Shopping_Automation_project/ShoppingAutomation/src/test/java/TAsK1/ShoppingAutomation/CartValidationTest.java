package TAsK1.ShoppingAutomation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartValidationTest extends BaseTest {


@Test
public void verifyCart() {

    driver.findElement(By.id("cartur")).click();

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.cssSelector("#tbodyid tr")
    ));

    List<WebElement> products = driver.findElements(
        By.cssSelector("#tbodyid tr td:nth-child(2)")
    );

    Assert.assertTrue(products.size() > 0, "Cart is empty!");

    String productName = products.get(0).getText().trim();

    System.out.println("Cart Product: " + productName);
    System.out.println("Total Cart Items: " + products.size());

    Assert.assertFalse(productName.isEmpty(), "Product name is blank!");

    System.out.println("Cart validation successful!");
}
}