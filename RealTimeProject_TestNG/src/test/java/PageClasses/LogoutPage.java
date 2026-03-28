package PageClasses;

import org.openqa.selenium.By;

public class LogoutPage {
	
	public static By logoutIcon() {
		return By.xpath("//a[text()='Logout']");
	}

	public static By HomeIcon() {
		return By.xpath("//a[text()='Home']");
	}
	
	
}
