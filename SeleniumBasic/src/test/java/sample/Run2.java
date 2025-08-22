package sample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Run2 {
	@Test(groups ="smoke")
	public void check3() {
		System.out.println("==3rd method==");
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.ajio.com");
		
	}
	@Test(groups="regression")
	public void check4() {
		System.out.println("==4th method==");
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.myntra.com");
	}
	

}
