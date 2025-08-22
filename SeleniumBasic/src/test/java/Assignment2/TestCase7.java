package Assignment2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase7 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		Thread.sleep(2000);
		driver.findElement(By.id("APjFqb")).sendKeys("iphone");
		Thread.sleep(2000);
	    List<WebElement> iphone = driver.findElements(By.xpath("//div[@class=\"pcTkSc\"]"));
	    for(WebElement phonePrint:iphone)
	    {
	   String autoSugg = phonePrint.getText();
	   Thread.sleep(2000);
	   System.out.println(autoSugg);
	   if(autoSugg.contains("Apple iPhone 14"))
	   {
		   phonePrint.click();
		   break;
	   }
	    }
	

		
	}

}
