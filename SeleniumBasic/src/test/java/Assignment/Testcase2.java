package Assignment;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import webDriver.SwitchTo;

public class Testcase2 {

	private static final String WebElement = null;

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.name("q"));
		ele.sendKeys("book");
		ele.submit();
		String pare = driver.getWindowHandle();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(@title,'The Magic Of The Lost Temple')]")).click();
		Set<String> windows = driver.getWindowHandles();
		windows.remove(pare);
		for(String child : windows)
		{
			driver.switchTo().window(child);
		}
		
		
		
		//WebElement bookprice = driver.findElement(By.xpath("//a[contains(@title,'RBD Publication Bihar Police Constable Total 55')]/..//div[contains(text(),'112')]"));
		//System.out.println(bookprice);
		
	
		

				
	}

}
