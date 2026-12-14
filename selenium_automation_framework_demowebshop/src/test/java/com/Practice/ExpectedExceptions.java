package com.Practice;

import org.testng.annotations.Test;

public class ExpectedExceptions {
	@Test(expectedExceptions = ArithmeticException.class)
	void testMethod()
	{ 
		int  a= 1;
		int b= 0 ;
		int div = a/b;
		System.out.println("divison :" + div);
	}

}
