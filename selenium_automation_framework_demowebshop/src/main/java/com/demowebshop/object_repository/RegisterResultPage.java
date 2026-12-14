package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterResultPage {
    WebDriver driver;
    public RegisterResultPage(WebDriver driver) {
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "//div[contains(text(),'Your registration completed')]")
    private WebElement registrationSuccessMessage;
    
    	public WebElement getRegistrationSuccessMessage() {
		     return getRegistrationSuccessMessage();
    }
}
