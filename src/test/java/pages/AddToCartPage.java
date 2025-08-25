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


	public class AddToCartPage {
	    WebDriver driver;
	    ExtentTest extTest;

	    public AddToCartPage(WebDriver driver, ExtentTest test) {
	        this.driver = driver;
	        this.extTest = test;
	    }

	    public boolean addProductToCart() {
	    	try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.elementToBeClickable(Locators.addToCartButton)).click();
	        wait.until(ExpectedConditions.elementToBeClickable(Locators.cartIcon)).click();
	        extTest.pass("Product added to cart and navigated to cart page");
	        return true;
	    	}
	    	catch(TimeoutException e)
	    	{
	    		Reporter.generateReport(driver, extTest, Status.FAIL,"product not added to cart ");
	    	}
			return false;
	    }
	}



