package webElementMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetRect {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@aria-label='Phone number, username, or email']")).sendKeys("78945632125");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@aria-label='Password']")).sendKeys("hasfatdabd");
		Rectangle button = driver.findElement(By.xpath("//button[@type='submit']")).getRect();
		System.out.println(button);
		System.out.println(button.getDimension());
		System.out.println(button.getPoint());
		System.out.println(button.x);
		System.out.println(button.y);
		System.out.println(button.getHeight());
		System.out.println(button.getWidth());
		
		

	}

}
