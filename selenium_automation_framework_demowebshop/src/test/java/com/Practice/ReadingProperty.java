package com.Practice;

import java.io.File;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadingProperty
{
	public static void main(String[] args) throws IOException 
	{
		// converting the property file in java understandable format 
		File file = new File("./src/test/resources/Common_Data/Login.Properties");
		
		// Introducing the file to the input stream 
		FileInputStream fis = new FileInputStream(file);
		
		// create the object of properties class to read the data
		Properties property = new Properties();
		
		// load the input stream into object properties
		property.load(fis);
		
		// read the data using keys
		 String BrowserName = property.getProperty("browser");
		 String url  = property.getProperty("applicationUrl");
		 String ValidMail = property.getProperty("email");
		 String validPassword  = property.getProperty("password");
		 
		 // printing the data
		 System.out.println("Browser name :" + BrowserName);
		 System.out.println("application url  :" + url);
		 System.out.println("Email :" + ValidMail);
		 System.out.println("Password :" + validPassword);
	}

}
