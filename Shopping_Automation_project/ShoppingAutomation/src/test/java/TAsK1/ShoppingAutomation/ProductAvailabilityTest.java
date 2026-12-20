package TAsK1.ShoppingAutomation;
	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.Assert;
	import org.testng.annotations.Test;

	import java.util.List;

	public class ProductAvailabilityTest extends BaseTest {

	    @Test
	    public void verifyProductAvailability() {

	        WebDriverWait wait =
	            new WebDriverWait(driver, Duration.ofSeconds(30));

	        wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.id("tbodyid")
	            )
	        );

	        List<WebElement> products = driver.findElements(
	            By.cssSelector("#tbodyid .card")
	        );

	        System.out.println("Total Products: " + products.size());

	        Assert.assertTrue(
	            products.size() > 0,
	            "No products available"
	        );

	        System.out.println("Product availability verified!");
	    }
	}


