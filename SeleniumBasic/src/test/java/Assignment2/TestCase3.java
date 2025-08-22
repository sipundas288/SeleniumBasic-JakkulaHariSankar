package Assignment2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/text-box");
		Thread.sleep(2000);
		driver.findElement(By.id("userName")).sendKeys("Abhished Das");
		Thread.sleep(2000);
		driver.findElement(By.id("userEmail")).sendKeys("abhiyop@gmail.com");
		driver.findElement(By.id("currentAddress")).sendKeys("cAddress");
		driver.findElement(By.id("permanentAddress")).sendKeys("pAddress");
		driver.findElement(By.xpath("//button[@id='submit']")).click();
		Thread.sleep(5000);
		List<WebElement> text = driver.findElements(By.xpath("//div[@class='border col-md-12 col-sm-12']"));
		for(WebElement data:text)
		{
		System.out.println(data.getText());
		Thread.sleep(2000);
		}
		
		
	}

}
