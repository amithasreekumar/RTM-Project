package PageClasses;

import org.openqa.selenium.By;

public class AppoinmentHisPage {
	
	public static By historyIcon() {
		return By.xpath("//a[text()='History']");
	}

	public static By panelHeading() {
		return By.xpath("//div[@class='panel-heading']");
	}
	
}
