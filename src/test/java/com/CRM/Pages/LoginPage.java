package com.CRM.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage 
{
	
	private WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
	
	private By email = By.xpath("//input[@id='email-id']");
	private By pass = By.xpath("//input[@id='password']");
	private By submit = By.xpath("//button[@id='submit-id']");
	
	
	public String enterdails()
	{
		driver.findElement(email).sendKeys("anks1@gmail.com");
		driver.findElement(pass).sendKeys("anks123");
		driver.findElement(submit).click();
		
		
		return driver.getCurrentUrl();
	}
	
	
	
	
	

}
