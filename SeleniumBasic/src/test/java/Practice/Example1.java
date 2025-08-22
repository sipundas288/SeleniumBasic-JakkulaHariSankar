package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Example1 {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.amazon.in/");
	Thread.sleep(2000);
	 WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
	 search.sendKeys("google pixel 9a");
	driver.findElement(By.id("nav-search-submit-button")).click();
	 Thread.sleep(2000);
	 List<WebElement> addcart = driver.findElements(By.xpath("//button[@name=\"submit.addToCart\"]"));
	 for(WebElement button : addcart) {
		 button.click();
		 Thread.sleep(2000);
	 }
	 
	
	
	
	}

}
