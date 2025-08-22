package SurpriseTest;




import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class TestCase4 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.woodenstreet.com/");
		Thread.sleep(3000);
		List<WebElement> ele = driver.findElements(By.xpath("//ul[@class='style_headerMenu__YKf8q ']/li"));
		for(WebElement print:ele)
		{
			System.out.println(print.getText());
			Thread.sleep(3000);
		}
		//practice
		/*driver.switchTo().frame("launcher");
		driver.findElement(By.xpath("//*[name()='svg' and @class='sc-1k07fow-1 igMThb']")).click();
		Thread.sleep(3000);
		WebElement talk = driver.findElement(By.id("//textarea[@id='composer-input']"));
		driver.switchTo().frame(talk);
		talk.sendKeys("Hi");*/
		
	

	}

}
