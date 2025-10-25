package com.CRM.TestCases;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.CRM.Utility.BaseClass;

public class LoginPageTestcases extends BaseClass {
	
	
	@BeforeClass
	public void pagesetup()
	{
		hp.clickOnSign();
	}
	
	
  @Test
  public void verifylogin() 
  {
	  
	 String ActURL = lp.enterdails();
	 
	 Assert.assertTrue(ActURL.contains("customers"),"Test Failed: URL not Matched");
	  
	  System.out.println("Test Passed: URL matched");
	  
  }
}
