package SurpriseTest;

import java.awt.RenderingHints.Key;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import ActionClass.KeyUpKeyDown;
import ActionClass.SendKey;

public class TestCase5 {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.instagram.com");
		WebElement userId = driver.findElement(By.name("username"));
		WebElement pass = driver.findElement(By.name("password"));
		Actions act = new Actions(driver);
		act.click(userId).sendKeys("Sipun@123").perform();
		/*System.out.println(userId.getAttribute("value"));
		act.click(userId).keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		act.click(pass).keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
			System.out.println(pass.getAttribute("value"));*/
		System.out.println(userId.getAttribute("value"));
		
		
	
		
		
		
		
		
		
		
	}

}
