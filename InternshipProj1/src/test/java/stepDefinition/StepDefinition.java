package stepDefinition;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import PageFactory.CreateCustomerPage;
import PageFactory.LoginPage;
import PageFactory.LogoutPage;
import Utilities.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseClass {
	
	WebDriver driver= BaseClass.initializeDrive();
	LoginPage obj= new LoginPage(driver);
	CreateCustomerPage newCust= new CreateCustomerPage(driver);
	LogoutPage logoutP=new LogoutPage(driver);
	

	@Given("user is in the login page of the application")
	public void user_is_in_the_login_page_of_the_application() {
	
	String loginTitle = getTitle();
	if(loginTitle.contains("Guru99 Bank Home Page"))
	{
	System.out.println("User is on the Login page");
	}
	}

	@Given("user enters the username as {string}")
	public void user_enters_the_username_as(String username) {
		obj.enterUserName(username);
	   
	}

	@Given("user enters the password as {string}")
	public void user_enters_the_password_as(String password) {
	   obj.enterPassword(password);
	}

	@When("user clicks on the login button")
	public void user_clicks_on_the_login_button() {
		obj.clickLoginBtn();
	   
	}

	@Then("validate user is navigated to the user home page")
	public void validate_user_is_navigated_to_the_user_home_page() {
		
		
		String homePage_Title=	getTitle();
		if(homePage_Title.contains("Manager HomePage")) 
		{
			System.out.println("you are successfuly logged in to the Homepage");
		}
		else
		{
			throw new NullPointerException ("Incorrect page opened");
		}
	   
	}
	
	@Then("user clicks in New Customer link")
	public void user_clicks_in_new_customer_link() {
		newCust.clickOnNewCustLink();
	}

	@Then("user enters the customername as {string}")
	public void user_enters_the_customername_as(String customerName) {
		newCust.enterCusName(customerName);
	}

	@Then("user selects the Gender")
	public void user_selects_the_gender() {
		newCust.selectGender();
	}
	@Then("user enters Date of Birth as {string}")
	public void user_enters_date_of_birth_as(String DOB) {
		newCust.enterDob(DOB);
	}

	@Then("user enters the address as {string}")
	public void user_enters_the_address_as(String address) {
		newCust.enterAddress(address);
	}

	@Then("user enters the City as {string}")
	public void user_enters_the_city_as(String City) {
		newCust.enterCity(City);
	}

	@Then("user enters the State as {string}")
	public void user_enters_the_state_as(String State) {
		newCust.enterState(State);
	}

	@Then("user enters the PIN as {string}")
	public void user_enters_the_pin_as(String PIN) {
		newCust.enterPIN(PIN);
	}

	@Then("user enters the Mobile Number as {string}")
	public void user_enters_the_mobile_number_as(String MobileNumber) {
		newCust.enterTeleNum(MobileNumber);
	}

	@Then("user enters the Email")
	public void user_enters_the_email() {
		newCust.enterEmail();
	   	}
	
	@Then("user passes the Password as {string}")
	public void user_passes_the_password_as(String Password) {
		newCust.enterPassword(Password);
	}

	@When("user clicks on Submit button")
	public void user_clicks_on_submit_button() {
		newCust.clickSubmit();
	}

	@Then("validate the new customer is created")
	public void validate_the_new_customer_is_created() {
		newCust.ValidateCustIDGeneration();
	}

	@Then("user captures the customer id")
	public void user_captures_the_customer_id() {
		String CustomerID=newCust.getCustID();
		System.out.println("Customer ID generated is "+CustomerID);
	}

	@Then("user clicks on New Account link")
	public void user_clicks_on_new_account_link() {
	    
	}

	@Then("user enters the customer id")
	public void user_enters_the_customer_id() {
	    
	}

	@Then("user selects the Account type")
	public void user_selects_the_account_type() {
	   
	}

	@Then("user enters the Initial deposit as {string}")
	public void user_enters_the_initial_deposit_as(String string) {
	   
	}



	@Then("validate the new Account is created")
	public void validate_the_new_account_is_created() {
	  
	}

	@When("user clicks on Log out button")
	public void user_clicks_on_log_out_button() {
		System.out.println("Clicking on logout button");
		
		logoutP.logout();
	    
	}

	@Then("popup is displayed")
	public void popup_is_displayed() {
		
	    
	}

	@Then("handle the popup alert")
	public void handle_the_popup_alert() {
		driver.switchTo().alert().accept();
	   
	}

	@Then("Verify user is redirected to the Login page")
	public void Verify_user_is_redirected_to_the_login_page() {
	
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleContains(getTitle()));
		
		String title= driver.getTitle();
		System.out.println(title);
		if(title.trim().equalsIgnoreCase("Guru99 Bank Home Page")) {
			System.out.println("User is logged out and redirected to the login page");
		}else {
			throw  new NullPointerException();
		}
	   
	}

	
	
	
	
	
	
	
	
	
	
	
	@Then("user closes the browser")
	public void user_closes_the_browser() {
		System.out.println("Closing the browser");
	   
		closeBrowser();
		
	}



	
	
}
