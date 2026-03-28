package TestClass;

import java.util.List;



import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClasses.AppoinmentHisPage;
import PageClasses.LoginPage;
import Utilities.BaseClass;
import Utilities.ListnerImplementation;

@Listeners(ListnerImplementation.class)

public class AppointmentHisTest extends BaseClass{
	
	
	
	
	@Test(retryAnalyzer=Utilities.RetryAnalyzer.class)
	public static void ValidateAppoinments() throws InterruptedException {
		
		
		NewAppoinmentTest.createAppoinment("03/30/2024","This is a pediatric appoinment");
		
		driver.findElement(LoginPage.hamburgerMenu()).click();	
		driver.findElement(AppoinmentHisPage.historyIcon()).click();
		
		List<WebElement> li=driver.findElements(AppoinmentHisPage.panelHeading());
		int x=li.size();
		System.out.println(li.size());
		Assert.assertEquals(1, x);
		
		System.out.println();
		
		
		
	}
	

}
