package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HoveClick {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://yonobusiness.sbi/login/yonobusinesslogin");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='userName']")).sendKeys("asfdfdgrhrh");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("12345");
		Thread.sleep(2000);
		WebElement hoverClick = driver.findElement(By.xpath("//div[contains(@class,'shownhide')]"));
	    Actions act = new Actions(driver);
	    Thread.sleep(1000);
	    act.clickAndHold(hoverClick).perform();
	    Thread.sleep(1000);
	    act.release().perform();
	   // System.out.println("Excicuted");
	}

}
