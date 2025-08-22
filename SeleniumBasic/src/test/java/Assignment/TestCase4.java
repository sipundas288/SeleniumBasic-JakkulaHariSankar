package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase4 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.nykaa.com/");
		Thread.sleep(2000);
		 List<WebElement> element = driver.findElements(By.tagName("a"));
		System.out.println(element.size());
		System.out.println(element);
		for(WebElement brand:element)
		{
			System.out.println(brand.equals("Brand Name"));
			
		}
		
		

	}

}
