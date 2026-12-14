package demowebshop.utilities;

import java.util.Set;


import org.openqa.selenium.WebDriver; 

public class WebDriverUtility 
{
	WebDriver driver ;
	public WebDriverUtility (WebDriver driver)
	{
		this.driver=driver;
	}
	
	// maximize the browser 
	public void maximizeBrowser() 
	{
		driver.manage().window().maximize();
	}
	
	// open the application
	public void openApp(String url) {
		driver.get(url);
	}
	 
	// terminate the browser 
	public void quitBrowser() {
		driver.quit();
	}
	
	// fetch the title
	public String FetchTitle() {
		 return driver.getTitle();
	}
	
	// fetch url
	public String FetchURL() {
		 return driver.getCurrentUrl();
	}
	
	// fetch window handle 
	public String windowHandle() {
		return driver.getWindowHandle();
	}
	
	// fetch window handles 
		public Set<String> windowHandles() {
			return driver.getWindowHandles();
		}
		
		// navigate to new application 
		public void navigateNewApplication(String url) {
			driver.navigate().to(url);
		}
		
		// refresh the page 
		public void refreshPage() {
			driver.navigate().refresh();
		}
		
		// handle the new window 
		public void switchToNewTab(String pageTitle) {
			for( String winID : driver.getWindowHandles())
			{
				driver.switchTo().window(winID);
				if(driver.getTitle().contains(pageTitle))
				{
					break; 
				}
			}
		}

}
