package sample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Run4 {
	@Test
	public void check7() {
		System.out.println("==7th method==");
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.google.com");
		
	}
	@Test
	public void check8() {
		System.out.println("==8th method==");
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.youtube.com");
	}
	

}
