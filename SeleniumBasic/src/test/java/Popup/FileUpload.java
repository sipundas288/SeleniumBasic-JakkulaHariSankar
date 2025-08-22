package Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/registration/createAccount?othersrcp=22636");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//p[contains(text(),'I have work experience (excluding internships)')]")).click();
		Thread.sleep(3000);
	    WebElement ele = driver.findElement(By.id("resumeUpload"));//sendKeys("C:\\Users\\sipun\\OneDrive\\Desktop\\SipunDas_Qa_Automation.pdf");
	    Thread.sleep(1000);
		ele.sendKeys("C:\\Users\\sipun\\OneDrive\\Desktop\\SipunDas_Qa_Automation.pdf");
		
	

	}

}
