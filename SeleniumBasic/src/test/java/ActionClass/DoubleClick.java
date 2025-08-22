package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testpages.herokuapp.com/styled/events/javascript-events.html");
		Thread.sleep(2000);
		WebElement dc = driver.findElement(By.xpath("//button[@id='ondoubleclick']"));
	    Thread.sleep(2000);
	    Actions act = new Actions(driver);
	    Thread.sleep(2000);
	    //doubleClick()
	    act.doubleClick(dc).perform();
	    //doubleClick(WE)
	    act.moveToElement(dc).doubleClick().perform();
	    //contextClick()
	    act.contextClick(dc).perform();
	    //contextClick(WE)
	    act.moveToElement(dc).contextClick().perform();
	    System.out.println("Excicuted");
	}

}
