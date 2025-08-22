package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Hover {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		WebElement hover = driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']"));//span[@contains(text90,'Account & action')
	    Thread.sleep(2000);
	    Actions act = new Actions(driver);
	    Thread.sleep(2000);
	    //act.moveToElement(dc).doubleClick().perform();
	    act.moveToElement(hover).perform();
	    System.out.println("Excicuted");
	}

}
