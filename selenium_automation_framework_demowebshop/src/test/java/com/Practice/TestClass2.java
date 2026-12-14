package com.Practice;

public class TestClass2 extends SampleBaseClass {
	public void testMethod1() throws InterruptedException{
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
	}
}
