package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import demowebshop.utilities.JavaUtility;

public class RegisterPage {
    WebDriver driver;
    public RegisterPage(WebDriver driver) {
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
        }
    
    @FindBy(id ="gender-male")
	 private WebElement maleRadioButton ; 
	 
	 @FindBy(id ="gender-female")
	 private WebElement femaleRadioButton ; 
	 
	 @FindBy(id ="FirstName")
	 private WebElement firstNameTextFiled ; 
	 
	 @FindBy(id ="LastName")
	 private WebElement lastNameTextFiled ; 
	 
	 @FindBy(id ="Email")
	 private WebElement emailTextFiled ; 
	 
	 @FindBy(id ="Password")
	 private WebElement passwordTextFiled ; 
	 
	 @FindBy(id ="ConfirmPassword")
	 private WebElement confirmpasswordTextFiled ; 
	 
	 @FindBy(id ="register-button")
	 private WebElement  registerButton  ;
	 public WebDriver getDriver() {
		 return driver;
	 }

	 public WebElement getMaleRadioButton() {
		 return maleRadioButton;
	 }

	 public WebElement getFemaleRadioButton() {
		 return femaleRadioButton; 
	 }

	 public WebElement getFirstNameTextFiled() {
		 return firstNameTextFiled;
	 }

	 public WebElement getLastNameTextFiled() {
		 return lastNameTextFiled;
	 }

	 public WebElement getEmailTextFiled() {
		 return emailTextFiled;
	 }

	 public WebElement getPasswordTextFiled() {
		 return passwordTextFiled;
	 }

	 public WebElement getConfirmpasswordTextFiled() {
		 return confirmpasswordTextFiled;
	 }

	 public WebElement getRegisterButton() {
		 return registerButton;
	 }
	 //Business Login
	 public void registerAsNewUser(String gender, String firstName,
			 String lastName, String emailA, String emailB, String password )
	 {     
		 JavaUtility ju = new JavaUtility();
		 if(gender.contains("male"))
	    {
			 maleRadioButton.click();
	     }
		 else {
			 femaleRadioButton.click();
		 }
		 
		 firstNameTextFiled.sendKeys(firstName);
		 lastNameTextFiled.sendKeys(lastName);
		 emailTextFiled.sendKeys(emailA + ju.getRandomNum() +emailB);
		 passwordTextFiled.sendKeys(password);
		 confirmpasswordTextFiled.sendKeys(password);
		 registerButton.click(); 
		 
		 
	 }
}
