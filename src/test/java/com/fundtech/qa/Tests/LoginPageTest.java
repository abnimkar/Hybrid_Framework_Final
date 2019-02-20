package com.fundtech.qa.Tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.fundtech.qa.Base.TestBase;
import com.fundtech.qa.Pages.HomePage;
import com.fundtech.qa.Pages.LoginPage;

public class LoginPageTest extends TestBase {

	
	
	LoginPage loginpage;
	HomePage homepage;
	
	//Created a Constructor which is calling Parent Class Constructor i.e TestBase()
	public LoginPageTest()
	{
		super();
	}
	
	
	@BeforeMethod
    public void setup()
	{
		initialization();
		loginpage = new LoginPage();
	}
	
	//login test
	@Test(priority=1)
	public void loginpagetitletest()
	{
		String title = loginpage.validatelogin();
		Assert.assertEquals(title, "Free CRM software in the cloud powers sales and customer service");
	}
	
	@Test(priority=2)
	public void crmLogoImagetest()
	{
		boolean flag = loginpage.valiadteCRMLogo();
		Assert.assertTrue(flag);
	}
	
	@Test(priority=3)
	public void logintest()
	{
		homepage = loginpage.login(prop.getProperty("Username"), prop.getProperty("Password"));
        	
	
	}
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
		
	}
}
