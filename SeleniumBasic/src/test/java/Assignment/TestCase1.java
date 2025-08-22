package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCase1 {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	driver.findElement(By.partialLinkText("Jewelry")).click();
	WebElement ele1 = driver.findElement(By.xpath("//a[@href='/create-it-yourself-jewelry' and @title='Show details for Create Your Own Jewelry']/../..//input[@value='Add to cart']"));
	System.out.println(ele1.getCssValue("color"));
	ele1.click();
	}

}
