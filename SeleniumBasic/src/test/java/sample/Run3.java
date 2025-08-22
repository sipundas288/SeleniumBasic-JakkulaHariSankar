package sample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Run3 {
	@Test(invocationCount = 2)
	public void check5() {
		System.out.println("==5th method==");
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.flipkart.com");
		
	}
	@Test
	public void check6() {
		System.out.println("==6th method==");
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.amazon.in");
	}
	

}
