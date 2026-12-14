package com.Practice;
import java.io.FileInputStream;


import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcelFile 
{
	public static void main(String[] args) throws IOException 
	{ 
		// create the object of file input Stream 
		FileInputStream fis = new FileInputStream("./src/test/resources/TestSpecificData/Test_Data.xlsx");
		
		// create the object of XSSFInputStream
		XSSFWorkbook  workbook = new XSSFWorkbook(fis);
		
		// navigate to sheet
		XSSFSheet sheet = workbook.getSheet("Registered_Data");
		
		// navigate to  row 
		  XSSFRow row = sheet.getRow(1);
		  
		// navigate to cell  
		  XSSFCell cell = row.getCell(0);
		  
		 // converting the cell value into string 
		    String cellValue = cell.getStringCellValue(); 
		    
		 // print the value 
		    System.out.println(cellValue);
		    
		  // close the workbook
		    workbook.close();
		    fis.close();
		
	}

}
