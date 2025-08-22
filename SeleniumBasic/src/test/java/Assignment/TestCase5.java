package Assignment;

import java.awt.Dimension;

import javax.lang.model.element.Element;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v129.domsnapshot.model.Rectangle;

public class TestCase5 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.vtiger.com/vtigercrm/");
		Thread.sleep(2000);
		WebElement signin = driver.findElement(By.xpath("//button[normalize-space()='Sign in']"));
		System.out.println("Tag Name of the web element:"+signin.getTagName());
		System.out.println("Attribute Name of the web element:"+signin.getAttribute("class"));
		Point location = signin.getLocation();
		System.out.println(location.getX());
		System.out.println(location.getY());
		
		
		
		
		
		
		
	}

}
