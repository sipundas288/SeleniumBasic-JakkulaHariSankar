package pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class InstaLogin {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.instagram.com");
		driver.findElement(By.name("username")).sendKeys("nhsuhshf");
		driver.findElement(By.name("password")).sendKeys("6454594");
		driver.navigate().refresh();
		driver.findElement(By.name("username")).sendKeys("nhsuhshf");
		driver.findElement(By.name("password")).sendKeys("6454594");
		

	}

}
