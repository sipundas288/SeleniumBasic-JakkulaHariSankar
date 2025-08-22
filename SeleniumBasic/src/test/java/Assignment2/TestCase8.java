package Assignment2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase8 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.lenskart.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='What are you looking for?']")).sendKeys("lens");
		Thread.sleep(2000);
	    List<WebElement> suggestion = driver.findElements(By.xpath("//li[@class=\"LI--x25p3f dfyySd\"]"));
	    for(WebElement print:suggestion)
	    {
	    	System.out.println(print.getText());
	    	Thread.sleep(1000);

	    }
	}

}
