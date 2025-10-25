package com.CRM.TestCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.CRM.Pages.HomePage;
import com.CRM.Utility.BaseClass;

public class HomePageTestcases extends BaseClass
{
  @Test(priority =1)
  public void VerifyURL() 
  {
	 // HomePage hp = new HomePage();
	  String ActtualURl = hp.getAppURL();
	  //Assert.assertEquals(ActtualURl,"crm");
	  
	  Assert.assertTrue(ActtualURl.contains("crm"),"Test Failed: URL not Matched");
	  
	  System.out.println("Test Passed: URL matched");
	  
	  
  }
  
  
  @Test(priority =2)
  public void VerifyTitle() 
  {
	 // HomePage hp = new HomePage();
	  String ActtualURl = hp.getAppTitle();
	  
	  Assert.assertTrue(ActtualURl.contains("Customer Service"),"Test Failed: title not Matched");
	  
	  System.out.println("Test Passed: title matched");
  }
  
  
  
  
  @Test(priority =3)
  public void Verifysignin() 
  {
	String nextPageURL=  hp.clickOnSign();
	
	Assert.assertTrue(nextPageURL.contains("login"),"Test Failed: URL not Matched");
	  
	  System.out.println("Test Passed: URL matched");
	  
 
	  
  }
  
  
  
  
  
}
