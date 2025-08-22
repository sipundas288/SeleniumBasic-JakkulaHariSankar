package webElementMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSlected {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement button = driver.findElement(By.xpath("//input[@type='radio' and @value='1']"));
		System.out.println(button.isSelected());
		button.click();
		Thread.sleep(2000);
		System.out.println("After Selecting");
		System.out.println(button.isSelected());
		
		  
		  
		 //.isSelected();
		//System.out.println(button);
		// button = driver.findElement(By.xpath("//input[@type='radio' and @value='1']"));
		/*System.out.println("AfterSelecting");
		boolean button2 = driver.findElement(By.xpath("//input[@type='radio' and @value='1']")).isSelected();
		
		System.out.println(button2);*/
				
	}

}
