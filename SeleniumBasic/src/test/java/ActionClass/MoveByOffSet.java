package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveByOffSet {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.xpath("(//a[contains(text(),'Electronics')])[1]"));
		
		Actions act = new Actions(driver);
		Thread.sleep(2000);
		//act.moveByOffset(450, 190).perform();
		act.moveToElement(ele, 588, 202).perform();
	}

}
