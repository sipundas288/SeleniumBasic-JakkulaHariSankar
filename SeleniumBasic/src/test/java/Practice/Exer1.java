package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Exer1 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		WebElement ele = driver.findElement(By.xpath("jdns"));
		
		Select sc =new Select(ele);
		sc.isMultiple();
	}

}
