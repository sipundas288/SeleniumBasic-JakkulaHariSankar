package sample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Run5 {
	@Test(invocationCount = 4,threadPoolSize = 2)
		public void check5() {
			System.out.println("==5th method==");
			WebDriver driver =new ChromeDriver();
			
			
		}
		@Test
		public void check6() {
			System.out.println("==6th method==");
			WebDriver driver =new ChromeDriver();
			
		}
		@Test
		public void check7() {
			System.out.println("==7th method==");
			WebDriver driver =new ChromeDriver();
		}
			@Test(invocationCount = 4,threadPoolSize = 3)
			public void check8() {
				System.out.println("==8th method==");
				WebDriver driver =new EdgeDriver();
	
			}
}
