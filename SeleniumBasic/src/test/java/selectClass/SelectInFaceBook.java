package selectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectInFaceBook {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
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
		
		
		
		
		
	}

}
