package webDriver;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GEtWindowHandles {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.demowebshop.tricentis.com/");
		String id = driver.getWindowHandle();
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("iphone");
		Thread.sleep(1000);
		driver.findElement(By.className("_2iLD__")).click();
		Thread.sleep(1000);
		driver.findElement(By.className("KzD1HZ")).click();
		System.out.println(id);
		 Set<String> ids = driver.getWindowHandles();
		 System.out.println(ids);
		
		
	}

}
