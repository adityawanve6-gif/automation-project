package com.Practice;

import org.testng.annotations.Test;

public class Priority {
	@Test(priority = -2, enabled = true)
	void patientRegistrartion()
	{
	System.out.println("patientRegistrartion");	
	}
	
	@Test(priority = 0, dependsOnMethods = "patientRegistrartion")
	void patientDiganosys()
	{
	System.out.println("patientDignosys");	
	}
	
	@Test(priority = 2, enabled = false, dependsOnMethods = "patientRegistrartion")
	void patientBloodTestLab()
	{
	System.out.println("patientBloodTestLab");	
	}
	
	@Test(priority = 50, dependsOnMethods = "patientRegistrartion")
	void patientPrecription()
	{
	System.out.println("patientPrecription");	
	}

}
