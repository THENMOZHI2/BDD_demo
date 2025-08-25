package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.AddToCartPage;
import pages.Checkoutpage;
import pages.CustomerInformation;
import pages.Loginpage;
import pages.Logoutpage;
import pages.Overviewpage;
import pages.SelectProductPage;


public class PlaceorderTest {
	Loginpage loginpage;
	SelectProductPage selectProductPage;
	AddToCartPage AddToCartpage;
	Checkoutpage checkoutpage;
	CustomerInformation customerinfo;
	Overviewpage Overview;
	Logoutpage logoutt;
	WebDriver driver=Hooks.driver;
	ExtentTest extTest=Hooks.extTest;

@Given("user is on the login page")
public void user_is_on_the_login_page() {
	String extresult="https://www.saucedemo.com/";
	String actResult=driver.getCurrentUrl();
	Assert.assertEquals(actResult, extresult);
  
}
@When("the user enter username as {string} and password as {string} and click the login button")
public void the_user_enter_username_as_and_password_as_and_click_the_login_button(String Username, String password) {
	loginpage=new Loginpage(driver,extTest);
	boolean actResult=loginpage.ValidateLogin(Username,password);
	Assert.assertTrue(actResult);
    
}
@When("the user selects the product")
public void the_user_selects_the_product() {
	
	 selectProductPage = new SelectProductPage(driver,extTest);
	boolean actResult=selectProductPage.selectProduct();
	Assert.assertTrue(actResult);
	
   
}
@When("the user clickls on Add to Cart button")
public void the_user_clickls_on_add_to_cart_button() {
	AddToCartpage = new AddToCartPage(driver,extTest);
	boolean actResult=AddToCartpage.addProductToCart();
	Assert.assertTrue(actResult);
    
}
@When("the user clcik on the cart icon")
public void the_user_clcik_on_the_cart_icon() {
    checkoutpage = new Checkoutpage(driver,extTest);
	boolean actResult=checkoutpage.proceedToCheckout();
	Assert.assertTrue(actResult);
}
@When("the user click on the checkout buttonAnd the user enter cutomer information and clcik continue button")
public void the_user_click_on_the_checkout_button_and_the_user_enter_cutomer_information_and_clcik_continue_button() {
	CustomerInformation customerinfo= new CustomerInformation (driver,extTest);
		boolean actResult=customerinfo.enterCustomerInfo("Thenmozhi","Nagaiya","605301");
		
		Assert.assertTrue(actResult);
    
}
@When("the user verifies the product and click Finish button")
public void the_user_verifies_the_product_and_click_finish_button() {
	   Overview= new Overviewpage(driver,extTest);
		boolean actResult=Overview.finishOrder();
		Assert.assertTrue(actResult);
}
@When("the  user clcik the logout button")
public void the_user_clcik_the_logout_button() {
	     logoutt = new  Logoutpage(driver,extTest);
		boolean actResult=logoutt.logout();
		Assert.assertTrue(actResult);
}
}
