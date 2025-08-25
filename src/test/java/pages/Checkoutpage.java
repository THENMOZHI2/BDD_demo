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


public class Checkoutpage {
	    WebDriver driver;
	    ExtentTest extTest;

	    public Checkoutpage(WebDriver driver, ExtentTest test) {
	        this.driver = driver;
	        this.extTest = test;
	    }

	    public boolean proceedToCheckout() {
	    
	        driver.findElement(Locators.cartIcon).click();

	       try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.elementToBeClickable(Locators.checkoutButton)).click();

	        extTest.pass("Proceeded to checkout successfully");
	        return true;
	       }
	       catch(TimeoutException e){
	    	   Reporter.generateReport(driver, extTest, Status.FAIL,"checkout page is not visible ");
			return false;
	       }
	    }
}


