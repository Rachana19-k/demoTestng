package com.crm.objectrepoutil;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateRegisterPage {

	    @FindBy(xpath="//input[@id='customer.firstName']")
		private WebElement firstname;
		
		@FindBy(xpath="//input[@id='customer.lastName']")
		private WebElement lastname;
		
		@FindBy(xpath="//input[@id='customer.address.street']")
		private WebElement address;
		
		@FindBy(xpath="//input[@id='customer.address.city']")
		private WebElement city;
		
		@FindBy(xpath="//input[@id='customer.address.state']")
		private WebElement state;
		
		@FindBy(xpath="//input[@id='customer.address.zipCode']")
		private WebElement zipcode;
		
		@FindBy(xpath="//input[@id='customer.phoneNumber']")
		private WebElement phoneno;
		
		@FindBy(xpath="//input[@id='customer.ssn']")
		private WebElement ssn;
		
		@FindBy(xpath="//input[@id='customer.username']")
		private WebElement username;
		
		@FindBy(xpath="//input[@id='customer.password']")
		private WebElement password;
		
		@FindBy(xpath="//input[@id='repeatedPassword']")
		private WebElement cnfpswd;
		
		@FindBy(xpath="//input[@value='Register']")
		private WebElement registerbtn;
	
public CreateRegisterPage(WebDriver driver) {
	PageFactory.initElements(driver,this);
}
public WebElement getFirstname() {
	return this.firstname;
}

public WebElement getLastname() {
	return this.lastname;
}

public WebElement getAddress() {
	return this.address;
}

public WebElement getCity() {
	return this.city;
}

public WebElement getState() {
	return this.state;
}

public WebElement getZipcode() {
	return this.zipcode;
}

public WebElement getSSN() {
	return this.ssn;
}

public WebElement getPhoneno() {
	return this.phoneno;
}

public WebElement getUsername() {
	return this.username;
}

public WebElement getPassword() {
	return this.password;
}

public WebElement getConfirmpswd() {
	return this.cnfpswd;
}

public WebElement getRegister() {
	return this.registerbtn;
}


public void navToRegisterPage(String FirstName,String LastName,String Address,String City,String State,String Zipcode,String SSN,String PhoneNumber,String UserName,String Password,String ConfirmPassword ) {
	firstname.sendKeys(FirstName);
    lastname.sendKeys(LastName);
    address.sendKeys(Address);
    city.sendKeys(City);
    state.sendKeys(State);
    zipcode.sendKeys(Zipcode);
    ssn.sendKeys(SSN);
    phoneno.sendKeys(PhoneNumber);
    username.sendKeys(UserName);
    password.sendKeys(Password);
    cnfpswd.sendKeys(ConfirmPassword);
    registerbtn.click();

}


}











