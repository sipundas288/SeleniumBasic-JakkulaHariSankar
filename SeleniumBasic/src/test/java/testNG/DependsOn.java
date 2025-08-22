package testNG;

import java.sql.Driver;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOn {
	
	@Test
	
	public void m1() {
		
		System.out.println("==================Method1============");
	}
	
	@Test
	
	public void m2() {
		
		Reporter.log("=======method2======",false);
	}
	@Test(dependsOnMethods = "m2")
	
	public void m3() {
		
		System.out.println("==================Method3============");
	}
	

}
