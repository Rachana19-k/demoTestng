package com.crm.objectrepoutil;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateAccountDetailsInfoPage {

	
	@FindBy(xpath="//td[@id='accountId']")
	private WebElement accountId;
	
	@FindBy(xpath="//td[@id='accountType']")
	private WebElement accountType;
	
	public CreateAccountDetailsInfoPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getAccountId() {
		return this.accountId;
	}
	
	public WebElement getAccountType() {
		return this.accountType;
	}
	
}
