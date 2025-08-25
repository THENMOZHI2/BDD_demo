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



public class Overviewpage {
	WebDriver driver;
    ExtentTest extTest;

    public Overviewpage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.extTest = test;
    }

    public boolean finishOrder() {
    	try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(Locators.finishButton)).click();
        extTest.pass("Order finished successfully");
        return true;
    	}
    	catch(TimeoutException e){
    		Reporter.generateReport(driver, extTest, Status.FAIL,"overview page is not visible ");
    		return false;
    	}
    }

}
