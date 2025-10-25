package com.CRM.Utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

import com.CRM.Pages.HomePage;
import com.CRM.Pages.LoginPage;

public class BaseClass 
{
	
	public WebDriver driver;
	public HomePage hp;
	public LoginPage lp;
	
	
	@BeforeTest
	public void setup()
	{
		
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationplayground.com/crm/");
		
		 hp = new HomePage(driver);
		 lp = new LoginPage(driver);
		
		
	}
	
	
	
	
	

}
