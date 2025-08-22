package Assignment2;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ajio.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Search AJIO']")).sendKeys("kurta");
		driver.findElement(By.xpath("//span[@class='ic-search']")).click();
		driver.findElement(By.xpath("//span[contains(text(),'price')]")).click();
		driver.findElement(By.xpath("//label[@class=\"facet-linkname facet-linkname-pricerange facet-linkname-Rs.500-1000\"]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//img[@alt=\"Product image of Nyrika Women Embroidery Straight Kurta Set\"])[1]")).click();
		String parent = driver.getWindowHandle();
		Set<String> windows = driver.getWindowHandles();
		windows.remove(parent);
		for(String win : windows)
		{
			driver.switchTo().window(win);
		}
		

	}

}
