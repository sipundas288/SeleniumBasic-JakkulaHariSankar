package KeysClass;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Example1 {

	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		/*driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.id("twotabsearchtextbox"));
		ele.sendKeys("mobile under 10000",Keys.ENTER);
		//ele.sendKeys(Keys.ENTER);*/
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		 WebElement day = driver.findElement(By.id("day"));
		 day.click();
//		 day.sendKeys(Keys.ARROW_DOWN);
//		 day.sendKeys(Keys.ARROW_DOWN);
//		 day.sendKeys(Keys.ARROW_DOWN);
		 
		 //VK stands for virtual key
		 Robot robo = new Robot();
		 robo.keyPress(KeyEvent.VK_DOWN);
		 robo.keyRelease(KeyEvent.VK_DOWN);
		 Thread.sleep(2000);
		 robo.keyPress(KeyEvent.VK_DOWN);
		 robo.keyRelease(KeyEvent.VK_DOWN);
		 
	}

}
