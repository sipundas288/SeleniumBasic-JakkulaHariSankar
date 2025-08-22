package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendKey {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		WebElement usarName = driver.findElement(By.xpath("//input[@name=\"username\"]"));
		WebElement password = driver.findElement(By.xpath("//input[@aria-label=\"Password\"]"));
		Actions act = new Actions(driver);
		act.sendKeys(usarName, "adsfsfdsgf").perform();
		Thread.sleep(2000);
		act.click(password).sendKeys("123456").perform();

	}

}
