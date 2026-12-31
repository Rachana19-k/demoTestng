package com.crm.objectrepoutil;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateLoginPage {

	@FindBy(xpath="//a[text()='Register']")
	private WebElement register;
	
	@FindBy(xpath="//input[@name='username']")
	private WebElement username;
	
	@FindBy(xpath="//input[@name='password']")
	private WebElement password;
	
	@FindBy(xpath="//input[@value='Log In']")
	private WebElement login;
	
	@FindBy(xpath="//li[text()='ATM Services']")
	private WebElement atm; 
	
	public CreateLoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	public WebElement getRegister() {
		return this.register;
	}
	
	public WebElement getUserName() {
		return this.username;
	}
	
	public WebElement getPassword() {
		return this.password;
	}
	

	public WebElement getLogin() {
		return this.login;
	}
	
	
	
	
	public void navToRegister() {
		register.click();
	}
	
	public void navToLogin(String Username,String Password) {
		username.sendKeys(Username);
		password.sendKeys(Password);
		login.click();
	}
	
	public void navToLoginapp(String Username,String Password) {
		username.sendKeys(Username);
		password.sendKeys(Password);
		login.click();
	}
}