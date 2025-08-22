package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InstaLoginPage {

		WebDriver driver;
		public InstaLoginPage(WebDriver driver) {
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		@FindBy(name = "username")
		private WebElement untf;
		
		@FindBy(name ="password")
		private WebElement pwtf;
		public WebElement getUntf() {
			return untf;
		}

		public WebElement getPwtf() {
			return pwtf;
		}
		

}



