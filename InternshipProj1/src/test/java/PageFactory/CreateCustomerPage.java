package PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.CommonFunctions;

public class CreateCustomerPage {
	
	WebDriver driver;
	
	public CreateCustomerPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//*[text()='New Customer']")
	WebElement newCustLink;
	
	@FindBy(xpath="//input[@name='name']")
	WebElement CustomerName;
	
	@FindBy(xpath="//td/input[@type='radio'][1]")
	WebElement Gender;
	
	@FindBy(xpath="//input[@type='date']")
	WebElement DOB;
	
	@FindBy(xpath="//textarea[@name='addr']")
	WebElement Address;
	
	@FindBy(xpath="//input[@name='city']")
	WebElement City;
	
	@FindBy(xpath="//input[@name='state']")
	WebElement State;
	
	@FindBy(xpath="//input[@name='pinno']")
	WebElement PIN;
	
	@FindBy(xpath="//input[@name='telephoneno']")
	WebElement Telephone_Num;
	
	@FindBy(xpath="//input[@name='emailid']")
	WebElement Email;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement Password;
	
	@FindBy(xpath="//input[@name='sub']")
	WebElement Submit;
	
	@FindBy(xpath="//input[@name='res']")
	WebElement Reset;
	
	@FindBy(xpath="//*[text()='Customer ID']")
	WebElement CustID;
	
	@FindBy(xpath="//*[text()='Customer ID']//following-sibling::td")
	WebElement CustIDVal;
	
	public void clickOnNewCustLink() {
		newCustLink.click();
	}
	
	public  void enterCusName(String name) {
		CustomerName.sendKeys(name);
	}
	
	public  void selectGender() {
		Gender.click();
	}
	
public  void enterDob(String dob) {
		DOB.sendKeys(dob);
	}

public  void enterAddress(String addr) {
	Address.sendKeys(addr);
}


public  void enterCity(String city) {
	City.sendKeys(city);
}


public  void enterState(String state) {
	State.sendKeys(state);
}

public  void enterPIN(String pin) {
	PIN.sendKeys(pin);
}

public  void enterTeleNum(String num) {
	Telephone_Num.sendKeys(num);
}

public  void enterEmail() {
	Email.sendKeys(CommonFunctions.generateRandomEmailID());
}

public  void enterPassword(String password) {
	Password.sendKeys(password);
}

public  void clickSubmit() {
	Submit.click();
}

public void ValidateCustIDGeneration() {
	boolean flag=CustID.isDisplayed();
	if (flag == true) {
		System.out.println("Customer ID is generated");
	}else {
		throw new NullPointerException("No Customer ID is generated");
	}
}

public  String getCustID() {
	String ID= CustIDVal.getText();
	return ID;
	
}


public  void clickReset() {
	Reset.click();
}




	
	
}
