package PageClasses;

import org.openqa.selenium.By;

public class LoginPage {
	
	public static By hamburgerMenu() {
		return By.xpath("//a[@id='menu-toggle']");
	}
	
	public static By LoginPageLink() {
		return By.xpath("//a[text()='Login']");
	}
	
	public static By username() {
		return By.xpath("//input[@id='txt-username']");
	}
	
	public static By password() {
		return By.xpath("//input[@id='txt-password']");
	}
	
	public static By LogInButton() {
		return By.xpath("//button[@id='btn-login']");
	}

}
