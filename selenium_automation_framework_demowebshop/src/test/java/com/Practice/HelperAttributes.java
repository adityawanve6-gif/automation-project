package com.Practice;

import org.testng.annotations.Test;

public class HelperAttributes {
	@Test
	 void testMethodA()
	 {
		System.out.println("testMethodA");
	 }

	@Test(dependsOnMethods = "testMethodA", alwaysRun = true)
	 void testMethodB()
	 {
		System.out.println("testMethodB");
	 }
	
	@Test(dependsOnMethods = "testMethodA", alwaysRun = true)
	 void testMethodC()
	 {
		System.out.println("testMethodC");
	 }

}
