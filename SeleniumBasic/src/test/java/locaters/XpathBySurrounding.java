package locaters;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathBySurrounding {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://amazon.in");
		Thread.sleep(3000);
		WebElement element = driver.findElement(By.xpath("//input[contains(@name,'field-keyw')]"));
		element.sendKeys("boldfit yoga mat");
		element.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//h2[contains(@aria-label,'Yoga Mats For Women Yoga Mat For Men Exercise Mat For Home Gym Mat Anti Slip YogaMate 5mm Workout Mat YogaMat For Kids Yoga Mate Gym Mats - Purple')]/../../..//button[@id='a-autoid-9-announce']")).click();
		
	}

}
