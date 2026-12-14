package com.demowebshop.login;


import java.io.File;

import java.io.FileInputStream;



import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import javax.swing.plaf.basic.BasicScrollPaneUI;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.object_repository.LoginPage;
import com.demowebshop.object_repository.WelcomePage;

import demowebshop.utilities.BaseClass;
import demowebshop.utilities.FileUtility;
import demowebshop.utilities.FrameWorkConstants;
import demowebshop.utilities.JavaUtility;
import demowebshop.utilities.ListenersImplementation;
import demowebshop.utilities.WaitUtility;
import demowebshop.utilities.WebDriverUtility;

@Listeners(ListenersImplementation.class)
public class LoginTest extends BaseClass 
{ 
	@Test(groups = "Smoke")
	public void loginAsValidUser() throws FileNotFoundException, IOException
	{ 
//	JavaUtility ju=new JavaUtility();
//	WelcomePage wp=new WelcomePage(driver);
//	LoginPage lp=new LoginPage(driver);
	
		// read the data from properties ord);
	
//		String browserName = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"browser");
//		String url = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"applicationUrl"); 
//		String validMail = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"email");
//		String validPassword = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"password"); 
//		
//		 file 
		FileUtility fu = new FileUtility();
		JavaUtility ju = new JavaUtility();
		WelcomePage wp = new WelcomePage(driver);
		LoginPage lp = new LoginPage(driver);
		
		wp.clickOnLoginLink();
		lp.loginAsValidUser(validEmail, validPassword);
//      
		Assert.assertTrue(wp.getValidUserEmailProfileLink().isDisplayed());
		Reporter.log("test case is pass", true);
		
		
//		WebDriver driver = null ;
//		
//		if (browserName.contains("chrome")) 
//		{
//			driver = new ChromeDriver();
//			
//		} else if (browserName.contains("edge"))
//		{
//			driver = new EdgeDriver();
//		}
//		
//		else if (browserName.contains("firefox"))
//		{
//			driver= new FirefoxDriver();
//		}
//		
//		WebDriverUtility wu = new WebDriverUtility(driver);
//		WaitUtility wtu = new WaitUtility(driver);
//		WelcomePage wp = new WelcomePage(driver);
//		LoginPage lp = new LoginPage(driver);
//		
//		wu.maximizeBrowser();
//		wtu.globalWait(10);
//		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
//		wu.openApp(url);
//		
//		//Click on login link
//		wp.clickOnLoginLink();
//		//driver.findElement(By.linkText("Log in")).click();
//		//Login as user
//
//		// 3. enter details 
//		lp.loginAsValidUser(validMail,validPassword);
////		driver.findElement(By.id("Email")).sendKeys(validMail);
////		driver.findElement(By.id("Password")).sendKeys(validPassword);
////		driver.findElement(By.id("RememberMe")).click();
////		driver.findElement(By.cssSelector("[class='button-1 login-button']")).click();
////		
//		// verify user is in log in or not 
//		if (wp.getValidUserEmailProfileLink().isDisplayed())
//		{
//			System.out.println("test case is pass");
//		}
////		 WebElement LoginMessage = driver.findElement(By.linkText("ingoleasmita7@gmail.com"));
      if(wp.getValidUserEmailProfileLink().isDisplayed())
     {
	    	  System.out.println("User is log in ");
	      }
		
	      else 
	      {
	    	  System.out.println("User is not logeed in ");
	    	  TakesScreenshot ts = (TakesScreenshot) driver;
	    	    File src = ts.getScreenshotAs(OutputType.FILE);
	    	    
	    	    File trg = new File("./Failure_screenshot/ss"+ju.getTimeStamp()+".png");
	    	    FileHandler.copy(src,trg);
	    
	      }
		
		//wu.quitBrowser();
	}
}


