package com.Practice;

import org.testng.annotations.Test;

public class InvocationCount {
	@Test(invocationCount =10)
	void testMethod()
	{ 
		System.out.println("executing test method");
	}
	
	@Test(timeOut = 3000)
	void testMethod1() throws InterruptedException
	{
		System.out.println("executing test method 1");
		Thread.sleep(4000);
	}

}
