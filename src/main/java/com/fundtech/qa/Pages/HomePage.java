package com.fundtech.qa.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.fundtech.qa.Base.TestBase;

public class HomePage extends TestBase {
	
	@FindBy(xpath="//div[@id='dispAlertMessage']/following-sibling::table/descendant::td[2]/font")
	WebElement usernamelabel;
	
	@FindBy(xpath="//a[contains(text(),'Contacts')]")
	WebElement contactsLink;
	
	@FindBy(xpath="//a[contains(text(),'New Contact')]")
	WebElement newcontactsLink;
	
	@FindBy(xpath="//a[contains(text(),'Deals')]")
	WebElement dealsLink;

	@FindBy(xpath="//a[contains(text(),'Tasks')]")
	WebElement tasksLink;
	
	public HomePage()
	{
		PageFactory.initElements(driver, this);
	}
	
	public boolean verifyCorrectUserName()
	{
		return usernamelabel.isDisplayed();
		
	}
	
	public String verifyHomePagetitle()
	{
		return driver.getTitle();
	}
	
	public ContactsPage clickonContactsLink()
	{
		contactsLink.click();
		
		return new ContactsPage();
	}
	
	public DealsPage clickonDealsLink()
	{
		contactsLink.click();
		
		return new DealsPage();
	}
	
	public TaskPage clickonTaskLink()
	{
		contactsLink.click();
		
		return new TaskPage();
	}

	public void clickonNewContactlink()
	{
		Actions action = new Actions(driver);
		action.moveToElement(newcontactsLink).build().perform();
		newcontactsLink.click();
	}
	
}
