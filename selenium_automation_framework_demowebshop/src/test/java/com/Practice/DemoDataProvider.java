package com.Practice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DemoDataProvider {
	
	@DataProvider(name = "Students")
	Object[][] getData() {
		Object[][] data = new Object[][] {
			{"Student1","Ram"},
			{"Student2","Shyam"},
			{"Student3","Rita"}
		};
		return data;
	}
	@Test(dataProvider = "Students")
	void studentsDentails(String student,String name) {
		System.out.println("The name of "+student+" is "+name);
	}

}
