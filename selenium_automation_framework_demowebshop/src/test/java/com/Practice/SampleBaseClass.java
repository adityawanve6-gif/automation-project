package com.Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class SampleBaseClass {
	public WebDriver driver;
	@Parameters("browser")
	@BeforeMethod
	public void cofigBeforeMethod(String browser) {
		System.out.println("Initilizing test method execution");
		if (browser.contains("chrome")) {
			driver=new ChromeDriver();
		} else if (browser.contains("edge")) {
			driver=new EdgeDriver();
		}
	}
	@AfterMethod
	public void cofigAfterMethod() {
		System.out.println("Terminating test method execution");
	}
	
}
