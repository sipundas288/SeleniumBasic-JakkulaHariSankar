import java.awt.Window;
import java.time.Duration;
import java.util.logging.FileHandler;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import screenshot.TakeScreenshot;

public class Practice1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		Thread.sleep(2000);
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOf(null));
//		FluentWait wait =new FluentWait(driver);
//		wait.pollingEvery(Duration.ofSeconds(1));
//		wait.withTimeout(Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOf(null));
		
//		
//		

		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scroollBy(0,1000)");
		js.executeScript("window.scrollInto(0,2000)");
		
		TakeScreenshot ts= (TakeScreenshot)driver;
		
		
		
	
	
		
		
		
	}

}
