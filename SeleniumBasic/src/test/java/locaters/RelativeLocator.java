package locaters;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class RelativeLocator {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		 WebElement sbutton = driver.findElement(By.xpath("//input[@type='submit']"));
		driver.findElement(org.openqa.selenium.support.locators.RelativeLocator.with(By.tagName("input")).toLeftOf(sbutton)).sendKeys("Hello");		
		Thread.sleep(2000);
		WebElement sub = driver.findElement(By.xpath("//input[@type='button']"));
		driver.findElement(org.openqa.selenium.support.locators.RelativeLocator.with(By.tagName("input")).above(sub)).sendKeys("Hello");
	}

}
