package webElementMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		//System.out.println(driver.findElement(By.id("vote-poll-1")).getAttribute());
		System.out.println(driver.findElement(By.id("newsletter-subscribe-button")).getAttribute("value"));
		
		
		System.out.println(driver.findElement(By.xpath("//a[@href='/tricentis']")).getAttribute("href"));
		/*WebElement colour = driver.findElement(By.linkText("Register"));
		System.out.println(colour.getCssValue("color"));
		WebElement colour1 = driver.findElement(By.xpath("//h2[@class='topic-html-content-header']"));
		System.out.println(colour1.getCssValue("color"));*/
		
		
	}

}
