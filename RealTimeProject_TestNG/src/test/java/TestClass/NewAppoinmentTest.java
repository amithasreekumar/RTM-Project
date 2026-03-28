package TestClass;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClasses.NewAppoinmentPage;
import Utilities.BaseClass;
import Utilities.ListnerImplementation;

@Listeners(ListnerImplementation.class)

public class NewAppoinmentTest extends BaseClass {
	
	@DataProvider(name="bookappoinment")
	public Object[][] method(){
		return new Object[][] {
			{"03/30/2024","This is a pediatric appoinment"},
			{"12/09/1995","This is a old age appoinment"}
		};
	}
	
	@Test(dataProvider="bookappoinment",retryAnalyzer=Utilities.RetryAnalyzer.class)
	public static void createAppoinment(String date,String comment) throws InterruptedException {
		LoginTest.executeLogin();
		Thread.sleep(2000);
		driver.findElement(NewAppoinmentPage.makeAppoin()).click();
		
		WebElement ele= driver.findElement(NewAppoinmentPage.facility());
		Select dropDown= new Select(ele);
		dropDown.selectByIndex(0);
		
		driver.findElement(NewAppoinmentPage.visitDate()).sendKeys(date);
		driver.findElement(NewAppoinmentPage.comment()).sendKeys(comment);
		driver.findElement(NewAppoinmentPage.submitBtn()).click();
		Thread.sleep(2000);
		boolean flag1= driver.findElement(NewAppoinmentPage.validateMsg()).isDisplayed();
		boolean flag2= driver.findElement(NewAppoinmentPage.validatebookedMsg()).isDisplayed();
		
		if(flag1 && flag2 ==true) {
			System.out.println("new appointment is created and confirmed");
		}

		
	}
	
	
	
	

}
