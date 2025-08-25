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



public class Logoutpage {
	WebDriver driver;
    ExtentTest extTest;

    public Logoutpage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.extTest = test;
    }

    public boolean logout() {
    	try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(Locators.menuButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(Locators.logoutLink)).click();
        extTest.pass("User logged out successfully");
        return true;
    	}
    	catch(TimeoutException e)
    	{
    		Reporter.generateReport(driver, extTest, Status.FAIL,"Logout page is not visible ");
		return false;
    	}
    }
}
