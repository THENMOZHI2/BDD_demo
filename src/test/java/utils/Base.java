package utils;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;



public class Base {
	public static WebDriver driver;
	static final int TIME = 1800;

	public static void launchBrowser() {
		Properties prop = PropertyReader.readProperties();

		if (prop.getProperty("Browser").equalsIgnoreCase("Chrome")) {
//			
			driver = new ChromeDriver(); //chromeOptions

			// driver.get("https://www.saucedemo.com/");
			driver.manage().window().maximize();
		} else if (prop.getProperty("Browser").equalsIgnoreCase("FireFox")) {
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
		}

		driver.get(prop.getProperty("URL"));
	}

	public static void sleep1() {
		try {

			Thread.sleep(TIME);

		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();

		}

	}

	public static void sleep() {
		// TODO Auto-generated method stub
		
	}

}
