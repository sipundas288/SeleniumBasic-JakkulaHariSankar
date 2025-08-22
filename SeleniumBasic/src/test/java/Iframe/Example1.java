package Iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Example1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.selenium.dev/selenium/web/iframes.html");
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.id("email"));
		//driver.switchTo().frame("iframe1");
		//driver.switchTo().frame(0);
		driver.switchTo().frame(ele);
		Thread.sleep(2000);
		ele.sendKeys("Sipun");
		//driver.findElement(By.id("age")).sendKeys("1253");
		//driver.findElement(By.id("submitButton")).click();
		
	}

}
