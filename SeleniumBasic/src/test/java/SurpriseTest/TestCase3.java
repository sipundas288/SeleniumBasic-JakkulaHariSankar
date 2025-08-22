package SurpriseTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TestCase3 {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.swiggy.com/restaurants");
		Thread.sleep(2000);
		WebElement swiggy = driver.findElement(By.xpath("//*[name()='svg' and @class='VXJlj']"));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		File temp = swiggy.getScreenshotAs(OutputType.FILE);
		
		
		File perm = new File("./Screenshots/swiggy.png");
		
		
		FileHandler.copy(temp, perm);
		
	}

}
