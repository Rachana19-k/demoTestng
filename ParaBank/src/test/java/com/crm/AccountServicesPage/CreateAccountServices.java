package com.crm.AccountServicesPage;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.crm.objectrepoutil.CreateAccountDetailsInfoPage;
import com.crm.objectrepoutil.CreateAccountOpenedPage;
import com.crm.objectrepoutil.CreateAccountServicesPage;
import com.crm.objectrepoutil.CreateLoginPage;
import com.crm.objectrepoutil.CreateOpenNewAccountPage;
import com.crm.objectrepoutil.ExcelUtility;
import com.crm.objectrepoutil.FileUtility;
import com.crm.objectrepoutil.WebDriverUtility;

public class CreateAccountServices {

	@Test
	
	public void createAccountServices() throws Exception {
		FileUtility fu=new FileUtility();
		ExcelUtility eu=new ExcelUtility();
		//JavaUtility random=new JavaUtility();
		WebDriverUtility wu=new WebDriverUtility();
		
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
		
		String username=eu.readingDataFromExcel("Login", 1, 0);
		String password=eu.readingDataFromExcel("Login", 1, 1);
		
		CreateLoginPage clp=new CreateLoginPage(driver);
		clp.navToLoginapp(username,password);
		
		CreateAccountServicesPage cas=new CreateAccountServicesPage(driver);
	    cas.navToOpenNewAccount();
	    
	    CreateOpenNewAccountPage con=new CreateOpenNewAccountPage(driver);
	    
	    String Type=eu.readingDataFromExcel("AccountDetails", 1, 0);
	    
	    String id=eu.readingDataFromExcel("AccountDetails", 1, 1);
	    con.navToOpenNewAccountDetails(Type, id); 
	    
	    CreateAccountOpenedPage cap=new CreateAccountOpenedPage(driver);
	    cap.getAccountId().getText();
	    cap.navToAccountId();
	    
	    CreateAccountDetailsInfoPage cad=new CreateAccountDetailsInfoPage(driver);

        System.out.println(cad.getAccountId().getText());
	    System.out.println(cad.getAccountType().getText());
	     
	 
        wu.waitForElementToBePresent(driver, cap.getAccountId());
        cap.getAccountId().getText();
     
	    
	}

	}
