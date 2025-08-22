package sample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Run1 {
@Test(groups="smoke")
	public void check1() {
		System.out.println("==1st method==");
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.facebook.com");
	}
@Test(groups="regression")
	public void check2() {
		System.out.println("==2nd method==");
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.instagram.com");
		Reporter.log("abc",true);
	}
	

}
