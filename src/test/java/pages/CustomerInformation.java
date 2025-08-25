package pages;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectrepository.Locators;
import utils.Reporter;


public class CustomerInformation {
	 WebDriver driver;
	    ExtentTest extTest;

	    public CustomerInformation(WebDriver driver, ExtentTest test) {
	        this.driver = driver;
	        this.extTest = test;
	    }

	    public boolean enterCustomerInfo(String fName, String lName, String zip) {
	    	try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.firstName)).sendKeys(fName);
	        driver.findElement(Locators.lastName).sendKeys(lName);
	        driver.findElement(Locators.postalCode).sendKeys(zip);
	        driver.findElement(Locators.continueButton).click();
	        extTest.pass("Customer information entered successfully");
	        return true;
	    	}
	    	catch(TimeoutException e)
	    	{
	    		Reporter.generateReport(driver, extTest, Status.FAIL,"customer information  page is not visible ");
	    		return false;
	    	}
			
	    }
}
