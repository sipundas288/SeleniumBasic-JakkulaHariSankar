package sample;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class IfElse {
	@Test
	
	public void m1() {
//		if("hdfc".equals("hfdc")) {
//			System.out.println("pass");
//		}
//		else
//		{
//			System.out.println("fail");
//		}
		
		//Assert.assertEquals("hdfc", "hfdc");
		//System.out.println("Fail");
		
		SoftAssert sf = new SoftAssert();
		sf.assertTrue("hdfc".equals("hhdfc"));
		System.out.println("Executed");
		sf.assertAll();
	}
	
		

	

}
