package com.CRM.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage 
{
	
	//encapusalation= private data + public methods
	
	private WebDriver driver;
	
	
	//initialize driver>>> constructor 
	public HomePage(WebDriver driver)
	{
		this.driver= driver;
	}
	
	
	//data members Locators
	
	private By signin = By.xpath("//a[@id='SignIn']");
	
	
	
	//method
	
	public String getAppURL()
	{
	    return driver.getCurrentUrl();
		
	}
	
	public String getAppTitle()
	{
	    return driver.getTitle();
		
	}
	
	public String clickOnSign()
	{
		driver.findElement(signin).click();
		return driver.getCurrentUrl();
	}
	

}
