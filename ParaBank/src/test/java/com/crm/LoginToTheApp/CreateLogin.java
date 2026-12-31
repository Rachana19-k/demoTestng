package com.crm.LoginToTheApp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.crm.objectrepoutil.CreateLoginPage;
import com.crm.objectrepoutil.ExcelUtility;
import com.crm.objectrepoutil.FileUtility;


public class CreateLogin {

	@Test
	public void createLogin() throws Exception {
		FileUtility fu=new FileUtility();
		ExcelUtility eu=new ExcelUtility();
		//JavaUtility random=new JavaUtility();
		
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
	
}
}