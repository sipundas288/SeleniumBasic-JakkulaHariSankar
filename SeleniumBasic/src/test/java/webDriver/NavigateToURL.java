package webDriver;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToURL {

	public static void main(String[] args) throws MalformedURLException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to(new URL("https://www.youtube.com"));
		driver.findElement(By.name("search_query")).sendKeys("Songs");
		driver.findElement(By.xpath("(//button[@class='ytSearchboxComponentSearchButton ytSearchboxComponentSearchButtonDark'])[1]")).click();
		driver.findElement(By.xpath("(//yt-formatted-string[@aria-label='Ed Sheeran - Sapphire (Official Music Video) 3 minutes, 4 seconds'])[1]")).click();
		
	}

}
