package selectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Example1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.xpath("//select[@id=\"cars\"]"));
		Thread.sleep(2000);
		Select sec = new Select(ele);
		//System.out.println(sec.isMultiple());// isMultiple() rt - true
//		sec.selectByVisibleText("Volvo");
//		Thread.sleep(2000);
//		sec.deselectByIndex(0);
//		sec.selectByIndex(1);
//		Thread.sleep(2000);
//		sec.deselectByValue("saab");
//		Thread.sleep(3000);
//		WebElement firstOption = sec.getFirstSelectedOption();
//		System.out.println(firstOption.getText());
//	
		
		
	}

}
