package selectClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class Deselected {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		Thread.sleep(2000);
		//select by findElement
		//driver.findElement(By.xpath("//option[@value='volvo']")).click();
		//select by findElements
		driver.findElements(By.xpath("//select[@name='cars']"));//doubt
		WebElement ele = driver.findElement(By.xpath("//select[@id=\"cars\"]"));
		Thread.sleep(2000);
		Select sec = new Select(ele);
		sec.selectByContainsVisibleText("Volvo");
		sec.selectByIndex(1);
		sec.selectByValue("opel");
		sec.selectByVisibleText("Audi");
		Thread.sleep(3000);
		sec.deselectAll();
		System.out.println(sec.getFirstSelectedOption().getText());

	
	}

}
