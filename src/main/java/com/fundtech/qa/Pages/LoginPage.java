package com.fundtech.qa.Pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import com.fundtech.qa.Base.TestBase;

public class LoginPage extends TestBase {

	
	//PageFactory -OR
	
	@FindBy(name="username")
	WebElement username;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement login_button;
	
	@FindBy(xpath="//button[contains(text(),'Sign Up')]")
	WebElement signup_button;
	
	@FindBy(xpath="//img[contains(@class,'img-responsive')]")
	WebElement crmLogo;
	
	//Initializing Page Objects
	public LoginPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	//Actions:
	
	public String validatelogin()
	{
		return driver.getTitle();
	}
	
	public boolean valiadteCRMLogo()
	{
		return crmLogo.isDisplayed();
	}
	
	//login page is returning HomePage
	
	public HomePage login(String un,String pass)
	{
			username.sendKeys(un);
			password.sendKeys(pass);
			login_button.sendKeys(Keys.ENTER);
			return new HomePage();
	}
	
}
