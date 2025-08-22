package captcha;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

public class Example1 {

	public static void main(String[] args) throws InterruptedException, IOException, TesseractException {
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.irctc.co.in/");
		driver.findElement(By.xpath("//button[text()='OK']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()=' LOGIN ']")).click();
		Thread.sleep(2000);
		WebElement captcha = driver.findElement(By.xpath("//img[@class='captcha-img']"));

		File temp = captcha.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/captcha.png");
		FileHandler.copy(temp, dest);
		
		Tesseract tess = new Tesseract();
		tess.setDatapath("C:\\Tess4J-3.4.8-src\\Tess4J\\tessdata");
		String st = tess.doOCR(dest);
		String img = st.replace(" ", " ");
		System.out.println(img);
		driver.findElement(By.xpath("//input[@id='captcha']")).sendKeys(img);
		
		
		
		

	}

}
