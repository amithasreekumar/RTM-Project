package PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@name='uid']")
	WebElement Userid;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement Password;
	
	@FindBy(xpath="//input[@name='btnLogin']")
	WebElement Login_btn;
	
	@FindBy(xpath="//input[@name='btnReset']")
	WebElement Reset_btn;
	
	
	public void enterUserName(String userName) {
		Userid.sendKeys(userName);
	}
	
	public void enterPassword(String password) {
		Password.sendKeys(password);
	}
	
	public void clickLoginBtn() {
		Login_btn.click();
	}
	
	public void clickReset_btn() {
		Reset_btn.click();
	}
	
}


























