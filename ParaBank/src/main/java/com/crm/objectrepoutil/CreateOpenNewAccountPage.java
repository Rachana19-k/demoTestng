package com.crm.objectrepoutil;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOpenNewAccountPage {
	
	WebDriverUtility wu=new WebDriverUtility();

	@FindBy(xpath="//select[@id='type']")
	private WebElement type;
	
	@FindBy(xpath="//select[@id='fromAccountId']")
	private WebElement Id;
	
	@FindBy(xpath="//input[@value='Open New Account']")
	private WebElement openButton;
	
	public CreateOpenNewAccountPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
		 public WebElement getType() {
		    	return this.type;
		    }
		 
		 public WebElement getid() {
		    	return this.Id;
		    }
		 
		 public WebElement getOpenButton() {
		    	return this.openButton;
		    }
		
		 public void navToOpenNewAccountDetails(String Type,String id) {
			 wu.selectByVisibleText(type,Type);
			wu. selectByVisibleText(Id, id);
			openButton.click();
			 
		 }

}
