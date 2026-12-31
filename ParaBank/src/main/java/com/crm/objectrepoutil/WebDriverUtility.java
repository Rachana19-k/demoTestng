package com.crm.objectrepoutil;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	 WebDriver driver = null;

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    public void waitForPageToLoad(WebDriver driver) {

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    }

	    public void waitForElementToBePresent(WebDriver driver, WebElement element) {

	        wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    public void waitForElementToBeClickable(WebDriver driver, WebElement element) {

	        wait.until(ExpectedConditions.elementToBeClickable(element));
	    }

	    public void maximize(WebDriver driver) {

	        driver.manage().window().maximize();
	    }

	    public void switchToTabOnURL(WebDriver driver, String partialUrl) {

	        Set<String> set = driver.getWindowHandles();
	        Iterator<String> it = set.iterator();

	        while (it.hasNext()) {

	            String windowId = it.next();
	            driver.switchTo().window(windowId);

	            String actUrl = driver.getCurrentUrl();

	            if (actUrl.equals(partialUrl)) {
	                break;
	            }
	        }
	    }

	    public void switchToTabOnTitle(WebDriver driver, String partialtitle) {

	        Set<String> set = driver.getWindowHandles();
	        Iterator<String> it = set.iterator();

	        while (it.hasNext()) {

	            String windowId = it.next();
	            driver.switchTo().window(windowId);

	            String actTitle = driver.getCurrentUrl();

	            if (actTitle.equals(partialtitle)) {
	                break;
	            }
	        }
	    }

	    public void switchToFrame(WebDriver driver, int index) {

	        driver.switchTo().frame(index);
	    }

	    public void actions(WebDriver driver, WebElement ele) {

	        Actions action = new Actions(driver);
	        action.moveToElement(ele).perform();
	    }

	    public void selectByValue(WebElement ele, String attributevalue) {

	        Select sel = new Select(ele);
	        sel.selectByValue(attributevalue);
	    }

	    public void selectByIndex(WebElement ele, int index) {

	        Select sel = new Select(ele);
	        sel.selectByIndex(index);
	    }

	    public void selectByVisibleText(WebElement ele, String textvalue) {

	        Select sel = new Select(ele);
	        sel.selectByVisibleText(textvalue);
	    }
	}


