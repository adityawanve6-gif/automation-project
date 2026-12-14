package demowebshop.utilities;

import java.io.FileNotFoundException;

import java.io.IOException;

//import org.apache.poi.hssf.eventusermodel.dummyrecord.LastCellOfRowDummyRecord;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BaseClass {
	public static WebDriver driver;
	public FileUtility fu;
	public WebDriverUtility wdu;
	public String browserName;
	public String url;
	public String validEmail;
	public String validPassword;
	
	@BeforeSuite
	public void cofigBeforeSuite() {
		System.out.println("Initilizing Suite execution");
	}
	@BeforeTest
	public void cofigBeforeTest() {
		System.out.println("Initilizing Test execution");
	}
	@BeforeClass(alwaysRun = true)
	public void cofigBeforeClass() throws FileNotFoundException, IOException {
		System.out.println("Initilizing test class execution");
		//Read common data
		FileUtility fu = new FileUtility();
		browserName = fu.readKeyValue(FrameWorkConstants.propertyFilePath, "browser");
		 url = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"applicationUrl");
	    validEmail = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"email");
		 validPassword = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"password"); 
	}
	//@Parameters("browserName")
	@BeforeMethod(alwaysRun = true)
	public void cofigBeforeMethod() {
		System.out.println("Initilizing test method execution");
	
	//Launching the browser
		if (browserName.contains("chrome")) 
		{
			driver = new ChromeDriver();	
		} else if (browserName.contains("edge"))
		{
			driver = new EdgeDriver();
		}
		else if (browserName.contains("firefox"))
		{
			driver= new FirefoxDriver();
		}
		 wdu = new WebDriverUtility(driver);
		WaitUtility wu = new WaitUtility(driver);
	//maximize
		wdu.maximizeBrowser();
	//implicit wait
		wu.globalWait(10);
	//navigate to application
		wdu.openApp(url);;
	}
	
	@AfterMethod(alwaysRun = true)
	public void cofigAfterMethod() {
		System.out.println("Terminating test method execution");
		wdu.quitBrowser();
	}
	//Quit the Browser

	@AfterClass
	public void cofigAfterClass() {
		System.out.println("Terminating test class execution");
	}
	@AfterTest
	public void cofigAfterTest() {
		System.out.println("Terminating test execution");
	}
	@AfterSuite
	public void cofigAfterSuite() {
		System.out.println("Terminating suite execution");
	}
}
