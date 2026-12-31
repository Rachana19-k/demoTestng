package com.crm.RegisterToTheApp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.crm.objectrepoutil.CreateLoginPage;
import com.crm.objectrepoutil.CreateRegisterPage;
import com.crm.objectrepoutil.ExcelUtility;
import com.crm.objectrepoutil.FileUtility;
import com.crm.objectrepoutil.JavaUtility;
import com.crm.objectrepoutil.LogoutPage;


public class CreateRegister {

	@Test
	public void createContact() throws Exception {
		FileUtility fu=new FileUtility();
		ExcelUtility eu=new ExcelUtility();
		JavaUtility random=new JavaUtility();
		
		WebDriver driver = null;
		String browser = fu.readingDataFromPropertyFile("browser");
		String url = fu.readingDataFromPropertyFile("url");
		
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
		driver.get(url);
		driver.manage().window().maximize();
		CreateLoginPage cl=new CreateLoginPage(driver);
		cl.navToRegister();
		
		CreateRegisterPage crp=new CreateRegisterPage(driver);
		
		String firstname=eu.readingDataFromExcel("Register", 1, 0);
		String lastname=eu.readingDataFromExcel("Register", 1, 1);
		String address=eu.readingDataFromExcel("Register", 1, 2);
		String state=eu.readingDataFromExcel("Register", 1, 4);
		String city=eu.readingDataFromExcel("Register", 1, 3);
		String zipcode=eu.readingDataFromExcel("Register", 1, 5);
		String ssn =eu.readingDataFromExcel("Register", 1, 7);
		String phoneno =eu.readingDataFromExcel("Register", 1, 6);
		String username =eu.readingDataFromExcel("Register", 1, 8)+random.getRandomNumber();
		String password=eu.readingDataFromExcel("Register", 1, 9);
		String confirmpassword=eu.readingDataFromExcel("Register", 1, 10);
		
		crp.navToRegisterPage(firstname,lastname, address,state,city,zipcode,ssn,phoneno,username,password,confirmpassword);
		LogoutPage lo=new LogoutPage(driver);
		lo.navToLogOut();
		cl.navToLogin(username,password);
		
		eu.writeDataBackFromExcel("Login",1,0,username);
		eu.writeDataBackFromExcel("Login",1,1,password);
		
		
}
}