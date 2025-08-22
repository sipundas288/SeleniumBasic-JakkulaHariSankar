package selectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SlectAndPrint {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(2000);
		WebElement dob = driver.findElement(By.id("day"));
		Select sel1 = new Select(dob);
		sel1.selectByVisibleText("30");
		Thread.sleep(2000);
		WebElement month = driver.findElement(By.id("month"));
		Select sel2 = new Select(month);
		sel2.selectByValue("3");
		WebElement year = driver.findElement(By.id("year"));
		Select sel3 = new Select(year);
		sel3.selectByVisibleText("2002");
		driver.findElement(By.xpath("(//label[@class=\"_58mt\"])[3]")).click();
		Thread.sleep(2000);
		WebElement sle4 = driver.findElement(By.id("preferred_pronoun"));
		Select drop = new Select(sle4);
		drop.selectByIndex(1);
		List<WebElement> lis = sel1.getAllSelectedOptions();
		for(WebElement webElement1:lis)
		{
			System.out.println(webElement1.getText());
		}
		System.out.println("**************************************************");
		List<WebElement> lis1 = sel2.getAllSelectedOptions();
		for(WebElement webElement2:lis1)
		{
			System.out.println(webElement2.getText());
		}
		System.out.println("**************************************************");
		List<WebElement> lis3 = sel3.getAllSelectedOptions();
		for(WebElement webElement3:lis3)
		{
			System.out.println(webElement3.getText());
		}
		System.out.println("**************************************************");
		List<WebElement> lis4 = drop.getAllSelectedOptions();
		for(WebElement webElement4:lis4)
		{
			System.out.println(webElement4.getText());
		}
		System.out.println("**************************************************");
		List<WebElement> month1 = sel2.getOptions();
		for(WebElement webElement5:month1)
		{
			System.out.println(webElement5.getText());
		}

	}

}
