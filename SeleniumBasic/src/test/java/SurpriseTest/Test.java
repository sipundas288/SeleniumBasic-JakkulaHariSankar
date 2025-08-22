package SurpriseTest;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[contains(text(),'Facebook')]")).click();
		String tab1 = driver.getWindowHandle();
		Set<String> wids = driver.getWindowHandles();
		wids.remove(tab1);
		for(String tab2:wids)
		{
			driver.switchTo().window(tab2);
			Thread.sleep(3000);
		}
		driver.findElement(By.id("_r_12_")).sendKeys("hagvdtagdcsajndc");
		driver.findElement(By.id("_r_16_")).sendKeys("123546");

	}

}
