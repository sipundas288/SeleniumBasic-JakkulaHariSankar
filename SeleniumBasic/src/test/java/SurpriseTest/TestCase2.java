package SurpriseTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCase2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[contains(text(),'Jewelry')]")).click();
		driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
		Thread.sleep(2000);
		WebElement message = driver.findElement(By.xpath("//p[@class='content']"));
		wait.until(ExpectedConditions.elementToBeClickable(message));
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		//step 2
		File temp = message.getScreenshotAs(OutputType.FILE);
		
		//step 3
		File perm = new File("./Screenshots/message2.png");
		
		
		FileHandler.copy(temp, perm);
		
		
		
		

	}

}
