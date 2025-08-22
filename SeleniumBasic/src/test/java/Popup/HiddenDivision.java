package Popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HiddenDivision {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		//options.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(options);
	
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.makemytrip.com/");
		
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[normalize-space()='Jul']")).click();
		
	for(;;) {
		try {
		
		driver.findElement(By.xpath("//div[@aria-label='Fri Sep 05 2025']//p[1]")).click();
		break;
	}
	catch (Exception e) {
		driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
		}
	}
		

	}

}
