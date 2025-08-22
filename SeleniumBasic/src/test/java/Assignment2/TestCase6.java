package Assignment2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TestCase6 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		Thread.sleep(5000);
		WebElement ele = driver.findElement(By.xpath("//option[@value=\"volvo\"]"));
		ele.click();
		Select multi = new Select(ele);
		multi.selectByIndex(0);
		//Thread.sleep(2000);
		//multi.selectByIndex(1);
		
	}

}
