package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Instagram {

	public static void main(String[] args) throws IOException {
		
		//Step 1
		FileInputStream fis = new FileInputStream("C:\\Users\\sipun\\OneDrive\\Desktop\\Other\\InstaCommon.properties");
		
		//Step 2
		Properties prop = new Properties();
		
		//Step 3
		prop.load(fis);
		
		//Step 4
		String BROWSER = prop.getProperty("url");
		String UN = prop.getProperty("un");
		String PW = prop.getProperty("pw");
		
		WebDriver driver =  new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(BROWSER);
		driver.findElement(By.xpath("//input[@aria-label=\"Phone number, username, or email\"]")).sendKeys(UN);
		driver.findElement(By.xpath("//input[@aria-label=\"Password\"]")).sendKeys(PW);
		
		System.out.println(BROWSER);
		System.out.println(UN);
		System.out.println(PW);
		
		
		
		

	}

}
