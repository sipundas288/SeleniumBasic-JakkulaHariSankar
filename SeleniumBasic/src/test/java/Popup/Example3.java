package Popup;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Example3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/alerts");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@id='promtButton']")).click();
		Alert ale = driver.switchTo().alert();
		ale.sendKeys("12345");
		Thread.sleep(1000);
		//ale.dismiss();
	}

}
