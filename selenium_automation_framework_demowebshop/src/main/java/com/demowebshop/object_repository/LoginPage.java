package com.demowebshop.object_repository;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
    //Locate email
	@FindBy(id = "Email")
	private WebElement emailTextField;
	
	//Password
	@FindBy(id="Password")
	private WebElement passwordTextField;
	
	//Login button
	@FindBy(css="[value='Log in']")
	private WebElement loginButton;
	
	//Getters
	public WebElement getEmailTextField() {
		return emailTextField;
	}
	public WebElement getPasswordTextField() {
		return passwordTextField;
	}
	public WebElement getLoginButton() {
		return loginButton;
	}
	
	@FindBy(linkText = "Log in")
	private WebElement loginLink ;
	
	public WebElement getLoginLink()
	{
		return this.loginLink; 
	}
	//Business logic
	public void loginAsValidUser(String validEmail,String validPassword) {
		emailTextField.sendKeys(validEmail);
		passwordTextField.sendKeys(validPassword);
		loginButton.click();
		
		
	}
}
