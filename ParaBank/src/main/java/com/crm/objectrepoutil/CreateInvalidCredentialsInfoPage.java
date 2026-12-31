package com.crm.objectrepoutil;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateInvalidCredentialsInfoPage {

	@FindBy(xpath="//p[@class='error']")
	private WebElement ErrorMsg;
	
	
	public CreateInvalidCredentialsInfoPage(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}
	
	 public WebElement getErrorMsg() {
	    	return this.ErrorMsg;
	}
}
	
//	 public void navToErrorMsg(String errormsg ) {
//		  String errorMsg=ErrorMsg.getText();
//		 if(errorMsg.equals(errormsg))
//		 {
//			 System.out.println(errorMsg);
//		 }
//		 else {
//			 System.out.println("Error");
//		 }
//	 }}

