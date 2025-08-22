package webElementMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetText {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[@href='/books']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Computing and Internet')]/../..//input[@value='Add to cart']")).click();
		Thread.sleep(2000);
		WebElement name = driver.findElement(By.xpath("//p[@class='content']"));
		System.out.println(name.getText());
	}

}
