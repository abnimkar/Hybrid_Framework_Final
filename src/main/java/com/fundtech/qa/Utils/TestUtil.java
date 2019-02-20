package com.fundtech.qa.Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.apache.commons.*;
import org.apache.commons.io.FileUtils;

import com.fundtech.qa.Base.TestBase;

public class TestUtil extends TestBase {

	public static long PAGELOAD_TIMEOUT=50;
	public static long IMPLICIT_WAIT=50;
	public static String TEST_DATA_SHEET_PATH= System.getProperty("user.dir")+"\\src\\main\\java\\com\\fundtech\\qa\\testdata\\FreeCRM.xlsx";
	
	static Workbook book;
	static Sheet sheet;
	
	public void switchToFrame()
	{
		driver.switchTo().frame("mainpanel");
	}
	
	public static Object[][] getTestData(String sheetname)
	{
		FileInputStream file= null;
		try {
			file = new FileInputStream(TEST_DATA_SHEET_PATH);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		try {
			book = WorkbookFactory.create(file);
		} catch (EncryptedDocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvalidFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		sheet = book.getSheet(sheetname);
		Object[][] data = new Object[sheet.getLastRowNum()][sheet.getRow(0).getLastCellNum()];
		
		for(int i=0;i<sheet.getLastRowNum();i++)
		{
			for(int k=0;k<sheet.getRow(0).getLastCellNum();k++)
			{
				data[i][k] = sheet.getRow(i+1).getCell(k).toString();
			}
		}
		
		return data;
	}
	
	public static void takeSceenshotAtTheEndOfTest() throws IOException
	{
		File srcfile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		String currentdir=System.getProperty("user.dir");
		
	    FileUtils.copyFile(srcfile, new File(currentdir + "/screenshots/" + System.currentTimeMillis()+ ".png"));
	}
}
