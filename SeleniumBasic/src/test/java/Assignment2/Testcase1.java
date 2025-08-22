package Assignment2;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcase1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.snapdeal.com/");
		
		Thread.sleep(2000);
		//Enter head phone in the search button
		driver.findElement(By.id("inputValEnter")).sendKeys("headphone");
		Thread.sleep(2000);
		//click on the search button
		driver.findElement(By.xpath("//span[@class='searchTextSpan']")).click();
		Thread.sleep(5000);
		
		//Child tab
		
		driver.findElement(By.xpath("//p[contains(text(),'Portronics - Wireless Bluetooth Headset')]")).click();
		Thread.sleep(200);
		Set<String> windall = driver.getWindowHandles();
        Iterator<String> it = windall.iterator();
        String parentWindow = it.next();
        String childWindow = it.next();
    
		driver.switchTo().window(childWindow);
		WebElement title = driver.findElement(By.xpath("//h1[@class='pdp-e-i-head']"));
		Thread.sleep(2000);
		System.out.println(title.getText());
		WebElement price = driver.findElement(By.xpath("//span[@class=\"pdp-final-price\"]"));
		System.out.println(price.getText());
		WebElement delivery = driver.findElement(By.xpath("//p[@class=\"expect-delvry \"]"));
		System.out.println(delivery.getText());
		driver.switchTo().window(parentWindow);
		Thread.sleep(10000);
		driver.findElement(By.xpath("//img[@alt='Snapdeal Facebook Page']")).click();
	    String child2 = it.next();
	    Thread.sleep(5000);
		driver.switchTo().window(child2);
	
		
	}

}
