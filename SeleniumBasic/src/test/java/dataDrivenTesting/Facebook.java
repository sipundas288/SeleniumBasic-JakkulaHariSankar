package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	public static void main(String[] args) throws IOException {
		
		FileInputStream fil = new FileInputStream("https://www.facebook.com");
		Properties pro = new Properties();
		pro.load(fil);
	    String URL = pro.getProperty("url");
	    String UN = pro.getProperty("un");
	    String PW = pro.getProperty("pw");
	    
	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get(URL);
	    driver.findElement(By.id("")).sendKeys(UN);
	    driver.findElement(By.id("")).sendKeys(PW);
	    
		
		
		
		

	}

}
