package locaters;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAsex {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//input[@id='small-searchterms']/following-sibling::input")).click();
		//.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Search']/preceding-sibling::input")).sendKeys("Hello");
		
	}

}
