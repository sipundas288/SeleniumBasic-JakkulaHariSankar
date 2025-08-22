package syncronization;

import java.awt.Window;
import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FluentW {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		driver.manage().window().maximize();
		
		driver.get("https://shoppersstack.com/products_page/25");
		
		WebElement ele1 = driver.findElement(By.xpath("//div[contains(@class,'MuiInputBase-root MuiOutlinedInput-root')]"));
		//wait.until(ExpectedConditions.presenceOfElementLocated(ele1));
		//WebElement ele = driver.findElement(By.id("Check"));
		//wait.until(ExpectedConditions.);
	
		/*WebElement ele = driver.findElement(By.id("Check"));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		ele.click();*/
		/*FluentWait wait = new FluentWait(driver);
		wait.pollingEvery(Duration.ofSeconds(1));
		wait.withTimeout(Duration.ofSeconds(15));*/
		
		
			
			
		
	
	}

}
