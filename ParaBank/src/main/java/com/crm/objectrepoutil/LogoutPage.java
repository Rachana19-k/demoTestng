package com.crm.objectrepoutil;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {


	@FindBy(xpath="//a[text()='Log Out']")
	private WebElement logout;
	

	public LogoutPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getLogOut() {
		return this.logout;
		
	}
	
	public void navToLogOut() {
		logout.click();
	}
}
