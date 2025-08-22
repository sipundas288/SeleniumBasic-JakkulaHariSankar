package SurpriseTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCase7 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		driver.get("https://www.actitime.com/");
		WebElement wele = driver.findElement(By.xpath("//a[contains(text(),'Try actiTIME for Free')]"));
		Thread.sleep(200);
		System.out.println(wele.getCssValue("color"));
		
	}

}
