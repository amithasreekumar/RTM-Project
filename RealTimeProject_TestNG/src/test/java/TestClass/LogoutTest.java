package TestClass;

import java.util.NoSuchElementException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClasses.LoginPage;
import PageClasses.LogoutPage;
import Utilities.BaseClass;
import Utilities.ListnerImplementation;

@Listeners(ListnerImplementation.class)

public class LogoutTest extends BaseClass {
	
	@Test(retryAnalyzer=Utilities.RetryAnalyzer.class,groups="sanity")
	public static void logout() throws InterruptedException {
		LoginTest.executeLogin();
		Thread.sleep(2000);
		driver.findElement(LoginPage.hamburgerMenu()).click();
		driver.findElement(LogoutPage.logoutIcon()).click();
		driver.findElement(LoginPage.hamburgerMenu()).click();
		boolean flag1=driver.findElement(LogoutPage.HomeIcon()).isDisplayed();
		boolean flag2=driver.findElement(LoginPage.LoginPageLink()).isDisplayed();
		if(flag1 && flag2 == true) {
			System.out.println("user is successfuly logged out ");
		}else {
			new NoSuchElementException("failed");
		}
		
		
	}

}
