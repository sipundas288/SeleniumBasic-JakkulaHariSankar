package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginfacebook {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		Thread.sleep(2000);
		
		driver.findElement(By.id("email")).sendKeys("nhsuhshf");
		driver.findElement(By.id("pass")).sendKeys("6454594");
		driver.navigate().refresh();
		driver.findElement(By.id("email")).sendKeys("nhsuhshf");
		driver.findElement(By.id("pass")).sendKeys("6454594");

	}

}
