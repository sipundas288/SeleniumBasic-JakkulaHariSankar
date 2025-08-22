package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScroolByAmountScroolByWebElement {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
	//	WebElement webele = driver.findElement(By.xpath("//a[contains(text(),'Facebook')]"));
		Actions act = new Actions(driver);
		//act.scrollToElement(webele).perform();
		act.scrollByAmount(0, 1000).perform();

	}

}
