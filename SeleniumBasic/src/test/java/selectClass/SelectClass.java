package selectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClass {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Books")).click();
		Thread.sleep(2000);
		//selectByVisibleText
		WebElement drop = driver.findElement(By.id("products-orderby"));
		Select sel = new Select(drop);
		sel.selectByVisibleText("Created on");

		//selectByIndex
		WebElement display = driver.findElement(By.id("products-pagesize"));
		Select sel2 = new Select(display);
		sel2.selectByIndex(2);
		
		
	}

}
