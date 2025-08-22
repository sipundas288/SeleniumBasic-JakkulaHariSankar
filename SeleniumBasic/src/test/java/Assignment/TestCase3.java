package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://shoppersstack.com/");
		Thread.sleep(8000);
		driver.findElement(By.xpath("//span[normalize-space()='APPLE iPhone 13 Pro max']")).click();
		driver.findElement(By.xpath("//button[@id='compare']//*[name()='svg']")).click();
	}

}
