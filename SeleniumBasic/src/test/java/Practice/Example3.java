package Practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Example3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new  WebDriverWait(driver,Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone");
		Thread.sleep(5000);
		List<WebElement> suggestions = driver.findElements(By.xpath("//div[@role='dialog']"));
		System.out.println("Amazon");
		for(WebElement iphone:suggestions)
		{
			System.out.println(iphone.getText());
			Thread.sleep(2000);
			
		}
		System.out.println("flipkart");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@type='text' and @name='q']")).sendKeys("iphone");
		Thread.sleep(5000);
		List<WebElement> suggest = driver.findElements(By.xpath("//ul[@class='_1sFryS _2x2Mmc _3ofZy1']/li"));
		
		for(WebElement iphone1:suggest)
		{
			System.out.println(iphone1.getText());
			Thread.sleep(2000);
		}
		
			
		
		
		
	}

}
