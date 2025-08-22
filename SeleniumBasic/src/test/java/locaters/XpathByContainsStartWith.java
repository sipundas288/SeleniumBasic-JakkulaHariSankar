package locaters;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByContainsStartWith {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//p[starts-with(text(),'Welcome to the new')]"));
		//p[ends-with(text(),'Tricentis store!')]
	}

}
