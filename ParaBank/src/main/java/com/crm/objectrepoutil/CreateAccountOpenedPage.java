package com.crm.objectrepoutil;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateAccountOpenedPage {

	WebDriverUtility wu=new WebDriverUtility();
	 WebDriver driver;
	
	@FindBy(xpath="//a[@id='newAccountId']")
	private WebElement accountId;
	
	public CreateAccountOpenedPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getAccountId() {
		return this.accountId;
	}
	
	public void navToAccountId() {
		wu.waitForElementToBeClickable(driver,accountId);
		accountId.click();
	}
}
