package com.fundtech.qa.Tests;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pagination {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"//All_Drivers//chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.seleniumeasy.com/test/table-pagination-demo.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		//Thread.sleep(5000);
		
		List<WebElement> all_pages = driver.findElements(By.xpath("//a[contains(@class,'page_link')]"));
		int size_of_all_pages = all_pages.size();
		
		for(int i=0;i<size_of_all_pages;i++)
		{
			all_pages.get(i).click();
			
			Thread.sleep(3000);
		}
		
		driver.close();
	}




	}

