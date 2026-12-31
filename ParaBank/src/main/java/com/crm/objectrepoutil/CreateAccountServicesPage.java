package com.crm.objectrepoutil;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateAccountServicesPage {

	
	@FindBy(xpath="//a[text()='Open New Account']")
	private WebElement newAccount;
	

	@FindBy(xpath="//a[text()='Accounts Overview']")
	private WebElement accountsOverview;
	

	@FindBy(xpath="//a[text()='Transfer Funds']")
	private WebElement transferFunds;
	

	@FindBy(xpath="//a[text()='Log Out']")
	private WebElement logOut;
	
	
	public CreateAccountServicesPage (WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	public WebElement getNewAccount() {
		return this.newAccount;
	}
	
	public WebElement getAmountTransfer() {
		return this.accountsOverview;
	}
	
	public WebElement getTransferFunds() {
		return this.transferFunds;
	}
	
	public WebElement getLogOut() {
		return this.logOut;
		
	}
	
	public void navToOpenNewAccount() {
		newAccount.click();
}
}