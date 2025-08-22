package Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ParentWindow {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev/selenium/web/iframes.html");
		WebElement ele = driver.findElement(By.xpath(""));
		driver.switchTo().frame(ele);
		driver.findElement(By.xpath("")).sendKeys("Sipun");

	}

}
