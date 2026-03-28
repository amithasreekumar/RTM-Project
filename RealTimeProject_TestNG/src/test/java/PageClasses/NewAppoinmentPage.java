package PageClasses;

import org.openqa.selenium.By;

public class NewAppoinmentPage {

	
	public static By makeAppoin() {
		return By.xpath("//a[@id='btn-make-appointment']");
	}
	
	public static By facility() {
		
		return By.xpath("//select[@id='combo_facility']");
	}

public static By visitDate() {
	
	return By.xpath("//input[@id='txt_visit_date']");
}

public static By comment() {
	
	return By.xpath("//textarea[@id='txt_comment']");
}

public static By submitBtn() {
	
	return By.xpath("//button[@id='btn-book-appointment']");
}
	

public static By validateMsg() {
	
	return By.xpath("//h2[text()='Appointment Confirmation']");
}
	
public static By validatebookedMsg() {
	
	return By.xpath("//p[text()='Please be informed that your appointment has been booked as following:']");
}
}
