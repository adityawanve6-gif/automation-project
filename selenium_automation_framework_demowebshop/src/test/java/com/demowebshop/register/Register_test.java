package com.demowebshop.register;

import java.io.File;


import java.io.FileInputStream;



import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.object_repository.RegisterPage;
import com.demowebshop.object_repository.RegisterResultPage;
import com.demowebshop.object_repository.WelcomePage;

import demowebshop.utilities.BaseClass;
import demowebshop.utilities.DataProviderImplementation;
import demowebshop.utilities.ExcelUtility;
import demowebshop.utilities.JavaUtility;
import demowebshop.utilities.ListenersImplementation;

 //demowebshop.utilities 
@Listeners(ListenersImplementation.class)
public class Register_test extends BaseClass 
{
	@Test(groups = {"Smoke","Regression"})
	public void registerAsNewUser() throws FileNotFoundException, IOException 
	{ 
		JavaUtility ju  = new JavaUtility();
		
		
//		// read the data from properties file 
//				FileUtility fu = new FileUtility();
//				String browserName = fu.readKeyValue(FrameWorkConstants.propertyFilePath, "browser");
//				String url = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"applicationUrl");
//				String validMail = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"email");
//				String validPassword = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"password"); 
//				
//				// READ THE DATA FROM EXCEL FILE
				ExcelUtility eu = new ExcelUtility();
				 String gender = eu.readCellValue("Registered_Data", 2, 0); 
				 String firstName = eu.readCellValue("Registered_Data", 2, 1);
				 String lastName = eu.readCellValue("Registered_Data", 2, 2);
				 String emailA = eu.readCellValue("Registered_Data", 2, 3);
				 String emailB = eu.readCellValue("Registered_Data", 2, 4);
				 String password = eu.readCellValue("Registered_Data", 2, 5);
				 
				 WelcomePage wp = new WelcomePage(driver);
				 RegisterPage rp = new RegisterPage(driver);
				 
				 RegisterResultPage rrp = new RegisterResultPage(driver);
				 wp.clickOnRegisterLink();
				 rp.registerAsNewUser(gender, firstName, lastName, emailA, emailB, password);
				 //verify user is registered
				 Assert.assertTrue(rrp.getRegistrationSuccessMessage().isDisplayed());
			// Reporter.log("Test case: Pass",true);
				 
				 
//				 WebDriver driver = null ;
//					
//					if (browserName.contains("chrome")) 
//					{
//						driver = new ChromeDriver();
//						
//					} else if (browserName.contains("edge"))
//					{
//						driver = new EdgeDriver();
//					}
//					
//					else if (browserName.contains("firefox"))
//					{
//						driver= new FirefoxDriver();
//					}
//					
//					WebDriverUtility wu = new WebDriverUtility(driver);
//					WaitUtility wtu = new WaitUtility(driver);
//					WelcomePage wp = new WelcomePage(driver);
//					RegisterPage rp = new RegisterPage(driver);
//					RegisterResultPage rrp = new RegisterResultPage(driver);
//					wu.maximizeBrowser();
//					//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
//					wtu.globalWait(10);
//					wu.openApp(url);
//					//driver.get(url);
//					
//					//2 . click on register 
//					wp.clickOnRegisterLink();
//					//driver.findElement(By.linkText("Register")).click();
//					
//					
//					// 3. Enter personal details 
//					rp.registerAsNewUser(gender, firstName, lastName, emailA,  emailB, password);
////					if (gender.contains("male"))
////					{
////						driver.findElement(By.id("gender-male")).click();
////					}
////					else 
////					{
////						driver.findElement(By.id("gender-female")).click();
////					}
////					driver.findElement(By.id("FirstName")).sendKeys(firstName);
////					driver.findElement(By.id("LastName")).sendKeys(lastName);
////					driver.findElement(By.id("Email")).sendKeys(emailA +ju.getRandomNum()+ emailB);
////					driver.findElement(By.id("Password")).sendKeys(password);
////					driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
////					driver.findElement(By.id("register-button")).click();
////					
//					// 4. verify user is registered or not 
//					  WebElement confirmRegisterMessage = driver.findElement(By.xpath("//div[contains(text(),'Your registration completed')]"));
//				      if(rrp.getRegistrationSuccessMessage().isDisplayed())
//				      {
//				    	  System.out.println("Test case is pass");
//				      } 
//					
//				      else 
//				      {
//				    	  System.out.println("Test case is not  pass");
////				    	  TakesScreenshot ts = (TakesScreenshot) driver;
////				    	    File src = ts.getScreenshotAs(OutputType.FILE);
//				    	    
//				    	    File trg = new File("./Failure_screenshot/ss"+ju.getTimeStamp()+".png");
//				    	    FileHandler.copy(src,trg);
//				      }
//				      
//				    //wu.quitBrowser();
				} 
     @Test(dataProvider = "RegistrationData", dataProviderClass = DataProviderImplementation.class)
	 public void registerMultipleNewUser(String gender, String firstName, String lastName, 
			 String emailA, String emailB, String password){
	     JavaUtility ju = new JavaUtility();
	     WelcomePage wp = new WelcomePage(driver);
		 RegisterPage rp = new RegisterPage(driver);
		 RegisterResultPage rrp = new RegisterResultPage(driver);
		 wp.clickOnRegisterLink();
		 rp.registerAsNewUser(gender, firstName, lastName, emailA, emailB, password);
		 Assert.assertTrue(rrp.getRegistrationSuccessMessage().isDisplayed());
			 }
}
