package demowebshop.utilities;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderImplementation {
	@DataProvider(name ="RegistrationData")
	public static Object[][] getRegistrationData() throws FileNotFoundException, IOException
	{ 
		ExcelUtility eu = new ExcelUtility();
		return eu.getMultipleDataSets("UserRegistration");	
		
	}
}
