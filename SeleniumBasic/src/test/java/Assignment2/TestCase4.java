package Assignment2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase4 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("samsung galaxy s25 edge 5g");
		driver.findElement(By.id("nav-search-submit-button")).click();
		Thread.sleep(200);
		WebElement addkartValue = driver.findElement(By.id("nav-cart-count"));
		System.out.println("Add to cart value befor adding the product: "+addkartValue.getText());
		driver.findElement(By.xpath("//span[contains(text(),'Samsung Galaxy S25 Edge 5G AI Smartphone (Titanium JetBlack, 12GB RAM, 256GB Storage) | Precision Built with Titanium | Ultra-Sleek and Premium with a 200 MP Camera | Snapdragon 8 Elite for Galaxy')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='a-section a-spacing-none a-padding-none']//input[@id='add-to-cart-button']")).click();
		//driver.findElement(By.xpath("//button[@id=\"a-autoid-4-announce\"][1]")).click();
		Thread.sleep(3000);
		System.out.println("Add to cart value after adding the product: "+addkartValue.getText());
		
	}

}
