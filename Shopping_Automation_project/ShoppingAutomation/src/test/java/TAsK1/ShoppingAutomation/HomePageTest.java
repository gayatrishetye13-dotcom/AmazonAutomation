package TAsK1.ShoppingAutomation;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(priority = 1)
    public void verifyTitle() {

        String title = driver.getTitle();

        System.out.println("Website Title: " + title);

        Assert.assertTrue(
            title.contains("STORE"),
            "Title is incorrect"
        );
    }

    @Test(priority = 2)
    public void verifyURL() {

        String url = driver.getCurrentUrl();

        System.out.println("Website URL: " + url);

        Assert.assertTrue(
            url.contains("demoblaze.com"),
            "URL is incorrect"
        );
    }


@Test(priority = 3)
public void verifyProducts() {

    WebDriverWait wait =
        new WebDriverWait(driver, Duration.ofSeconds(30));

    wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("#tbodyid .card")
        )
    );

    int totalProducts = driver.findElements(
        By.cssSelector("#tbodyid .card")
    ).size();

    Assert.assertTrue(
        totalProducts > 0,
        "Products are not displayed"
    );

    System.out.println(
        "Total Products: " + totalProducts
    );

    System.out.println("Products verified successfully!");
}
}