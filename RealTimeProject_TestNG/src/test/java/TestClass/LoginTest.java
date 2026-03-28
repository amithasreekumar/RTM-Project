package TestClass;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClasses.LoginPage;
import Utilities.BaseClass;
import Utilities.ListnerImplementation;

@Listeners(ListnerImplementation.class)

public class LoginTest extends BaseClass {
	
	@Test(priority=0,retryAnalyzer=Utilities.RetryAnalyzer.class,groups="sanity")
	public static void executeLogin() {
		
		driver.findElement(LoginPage.hamburgerMenu()).click();	
		driver.findElement(LoginPage.LoginPageLink()).click();
		driver.findElement(LoginPage.username()).sendKeys("John Doe");
		driver.findElement(LoginPage.password()).sendKeys("ThisIsNotAPassword");
		driver.findElement(LoginPage.LogInButton()).click();
//		int x=9/0;	
//		System.out.println(x);
		
		

		
	}

}
