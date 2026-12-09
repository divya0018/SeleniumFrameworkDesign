package rahulshettyacademy;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import rahulshettyacademy.pageobject.LandingPage;
import rahulshettyacademy.pageobject.ProductCatalogue;

public class Loginpage {

public static void main(String[] args) throws InterruptedException {
		
        String name = "ZARA COAT 3";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		LandingPage page = new LandingPage(driver);
		page.goTo();
		page.loginApplication("viraaj09@gmail.com", "Qwert@1234");
		ProductCatalogue catalogue = new ProductCatalogue(driver);
		List<WebElement> products = catalogue.getProductList();
		catalogue.addToCart(name);
		
		

		
		

		
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		List<WebElement> cartproducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = cartproducts.stream().anyMatch(cartproduct -> cartproduct.getText().equalsIgnoreCase(name));
		Assert.assertTrue(match);
		driver.findElement(By.xpath("//button[normalize-space()='Checkout']")).click();
		WebElement searchbox = driver.findElement(By.cssSelector(".input[placeholder='Select Country']"));
		searchbox.sendKeys("Ind");
		
		List<WebElement> suggestions = driver.findElements(By.xpath("//button[@class = \"ta-item list-group-item ng-star-inserted\"]"));
		for(WebElement suggestion: suggestions) {
			System.out.println(suggestion.getText());
		}
		
		for(WebElement suggestion : suggestions) {
			if(suggestion.getText().equalsIgnoreCase("India")) {
				suggestion.click();
				break;
			}
		}
		driver.findElement(By.xpath("//div[@class = 'actions']/a")).click();
		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		driver.close();

	}

}
