package com.fundtech.qa.Tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.fundtech.qa.Base.TestBase;
import com.fundtech.qa.Pages.ContactsPage;
import com.fundtech.qa.Pages.HomePage;
import com.fundtech.qa.Pages.LoginPage;
import com.fundtech.qa.Utils.TestUtil;

import junit.framework.Assert;

public class HomePageTest extends TestBase {

	LoginPage loginpage;
	HomePage homepage;
	TestUtil testutil;
	ContactsPage contactpage;
	
	public HomePageTest()
	{
		super();
	}
	
	@BeforeMethod
	public void setup()
	{
		initialization();
		testutil = new TestUtil();
		contactpage= new ContactsPage();
		loginpage = new LoginPage();
		homepage = loginpage.login(prop.getProperty("Username"), prop.getProperty("Password"));
	}
	
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	
	@Test(priority=1)
	public void verifyHomePageTitleTest()
	{
		String homepagetitle = homepage.verifyHomePagetitle();
		Assert.assertEquals(homepagetitle,"CRMPRO");
	}
	
	@Test(priority=2)
	public void verifyUserName()
	{
		testutil.switchToFrame();
		Assert.assertTrue(homepage.verifyCorrectUserName());
	}
	
	@Test(priority=3)
	public void verifyContactslinkTest()
	{
		testutil.switchToFrame();
		contactpage = homepage.clickonContactsLink();
	}
}
