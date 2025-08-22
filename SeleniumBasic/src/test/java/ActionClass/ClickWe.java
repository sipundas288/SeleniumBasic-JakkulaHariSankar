package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ClickWe {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		WebElement link = driver.findElement(By.xpath("//span[@class=\"xvs91rp xwhw2v2 x2ltsn7\"]"));
	    Thread.sleep(2000);
	    Actions act = new Actions(driver);
	    // click(We)
	    //act.click(link).perform();
	   
	    //click
	    act.moveToElement(link).click().perform();
	    System.out.println("Excicuted");
		
	}

}
