package Practice;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Example2 {

	public static void main(String[] args) throws InterruptedException {
		/*WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Dimension size = driver.manage().window().getSize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Cart')]")).click();
		System.out.println(size);
		Thread.sleep(3000);*/
		
		/*WebDriver driver2 = new ChromeDriver();
		driver2.get("https://www.myntra.com");
		driver2.manage().window().setPosition(new Point(100,300));
		Thread.sleep(2000);
		WebElement search = driver2.findElement(By.xpath("//input[@class='desktop-searchBar']"));
		search.sendKeys("Boldfit Umbrella");
		Thread.sleep(2000);
		search.clear();
		Thread.sleep(2000);
		Point position = driver2.manage().window().getPosition();
		System.out.println(position);*/
		
		WebDriver driver3 = new ChromeDriver();
		driver3.get("https://www.youtube.com");
		driver3.manage().window().setPosition(new Point(300,100));
		Point position2 = driver3.manage().window().getPosition();
		System.out.println(position2);
		driver3.findElement(By.name("search_query")).sendKeys("TERI YAADEIN (SONG): YO YO HONEY SINGH | GRINI | NARGIS FAKHRI | BHUSHAN KUMAR | GLORY");
		driver3.findElement(By.xpath("//button[contains(@class,'ytSearchboxComponentSearchButtonDark')]")).click();
		Thread.sleep(3000);
		driver3.findElement(By.xpath("//yt-formatted-string[@aria-label='TERI YAADEIN (SONG): YO YO HONEY SINGH | GRINI | NARGIS FAKHRI | BHUSHAN KUMAR | GLORY 4 minutes, 47 seconds']")).click();
		Thread.sleep(8000);
		driver3.findElement(By.xpath("//button[@aria-label='Full screen keyboard shortcut f']")).click();
		
		
	}

}
