package pom;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class EnterUNusingPOM {
	public static void main(String[] args) throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.instagram.com");
		
		InstaLoginPage lp = new InstaLoginPage(driver);
		lp.getUntf().sendKeys("habxhbadcba");
		lp.getPwtf().sendKeys("aadsf");
		Thread.sleep(2000);
		driver.navigate().refresh();
		lp.getUntf().sendKeys("habxhbadcba");
		lp.getPwtf().sendKeys("aadsf");
		
//		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		
	}

}
