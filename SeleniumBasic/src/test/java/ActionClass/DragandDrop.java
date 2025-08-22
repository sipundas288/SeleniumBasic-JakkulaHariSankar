package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html#google_vignette");
		Thread.sleep(2000);
		WebElement src = driver.findElement(By.id("box1"));
		WebElement targ = driver.findElement(By.id("box101"));
		
		WebElement src1 = driver.findElement(By.id("box2"));
		WebElement targ1 = driver.findElement(By.id("box102"));
		
		WebElement src2 = driver.findElement(By.id("box3"));
		WebElement targ2 = driver.findElement(By.id("box103"));
		
		WebElement src3 = driver.findElement(By.id("box4"));
		WebElement targ3 = driver.findElement(By.id("box104"));
		
		WebElement src4 = driver.findElement(By.id("box5"));
		WebElement targ4 = driver.findElement(By.id("box105"));
		
		WebElement src5 = driver.findElement(By.id("box6"));
		WebElement targ5 = driver.findElement(By.id("box106"));
		WebElement src6 = driver.findElement(By.id("box7"));
		WebElement targ6 = driver.findElement(By.id("box107"));
		
		Actions act =new Actions(driver);
		Thread.sleep(2000);
		
		act.dragAndDrop(src, targ).perform();
		act.dragAndDrop(src1, targ1).perform();
		act.dragAndDrop(src2,targ2).perform();
		act.dragAndDrop(src3, targ3).perform();
		act.dragAndDrop(src4, targ4).perform();
		act.dragAndDrop(src5, targ5).perform();
		act.dragAndDrop(src6, targ6).perform();
		WebElement ele1 = driver.findElement(By.xpath("(//div[@id='box3'])[1]"));
		System.out.println(ele1.getCssValue("color"));

	
		
		
		//act.moveToElement(src,targ).perform();
		
	}

}
