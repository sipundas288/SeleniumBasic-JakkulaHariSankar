package webDriver;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchTo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.linkText("Facebook")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Twitter")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("YouTube")).click();
		
		//Window id for parent window
		String parentid = driver.getWindowHandle();
		System.out.println(parentid);
		
		//all window ids
		Set<String> allids = driver.getWindowHandles();
		System.out.println(allids);
		
		//Removing parent id
		allids.remove(parentid);
		System.out.println(allids);
		//Switchiong the driver control and close the child window
		
		
		for(String windowid : allids)
		{
			driver.switchTo().window(windowid);
			Thread.sleep(8000);
			//driver.close();
			
		}
		
		
		
		
		
		
		
		
		
	}

}
