package Utilities;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass {
	
	 static String browserName;
	 
	 public static WebDriver driver;
	 public static WebDriver initializeDrive()  {
		 try {
			browserName= FetchDataFromProperty.getDataFromProperty().getProperty("browser");
		 } catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		 }
		 
		if( browserName.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			try {
				driver.get(FetchDataFromExcel.getDataFromExcel(1, 0));
			} catch (EncryptedDocumentException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			driver.manage().window().maximize();
		}
		if( browserName.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			try {
				driver.get(FetchDataFromExcel.getDataFromExcel(1, 0));
			} catch (EncryptedDocumentException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			driver.manage().window().maximize();
		}
		if( browserName.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
			try {
				driver.get(FetchDataFromExcel.getDataFromExcel(1, 0));
			} catch (EncryptedDocumentException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			driver.manage().window().maximize();
		}
		 
		return driver; 
	 }
	 
	 public static String getTitle() {
		String title= driver.getTitle();
		return title;
	 }
	 public static void closeBrowser() {
		 driver.quit();
	 }
	 
	 public static void Imwait() {
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 }
	 

}
