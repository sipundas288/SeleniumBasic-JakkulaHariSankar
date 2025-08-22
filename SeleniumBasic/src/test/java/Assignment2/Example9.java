package Assignment2;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Example9 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[normalize-space()='Twitter']")).click();
		String parent = driver.getWindowHandle();
		Set<String> ids = driver.getWindowHandles();
		ids.remove(parent);
		for(String child:ids)
		{
			driver.switchTo().window(child);
			
		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[contains(text(),'Create account')]")).click();
		Thread.sleep(2000);	
		WebElement ele3 = driver.findElement(By.xpath("//input[@name='name']"));
		//driver.switchTo().frame(ele3);
		Thread.sleep(3000);
		ele3.click();
		ele3.sendKeys("jandcuscfnhsu");
	
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("123548");
		
		
		
		
		

	}

}
