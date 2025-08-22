package webDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com");
	Thread.sleep(2000);
	driver.findElement(By.name("q")).sendKeys("mobile");
	Thread.sleep(2000);
	driver.findElement(By.className("_2SmNnR")).click();
	Thread.sleep(2000);
	List<WebElement> links = driver.findElements(By.tagName("a"));
	System.out.println(links.size());
	driver.findElement(By.className("_2puWtW _3a3qyb")).click();
	
	
	

	}

}
