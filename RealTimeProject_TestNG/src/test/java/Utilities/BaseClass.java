package Utilities;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class  BaseClass {

	public static WebDriver driver;
	
	@BeforeMethod(alwaysRun=true)
	public void launchBrowser() throws IOException {
		
		ChromeOptions opt= new ChromeOptions();
		opt.addArguments("--disable-notifications");
		opt.addArguments("--incognito");
		
		String url= FetchDataFromProperty.getDataFromProperty().getProperty("url");
		String browserName= FetchDataFromProperty.getDataFromProperty().getProperty("browser");
		
		if(browserName.equalsIgnoreCase("chrome")) {
			driver= new ChromeDriver(opt);
			driver.get(url);
			driver.manage().window().maximize();
			
			
		}
		
		if(browserName.equalsIgnoreCase("firefox")) {
			driver= new FirefoxDriver();
			driver.get(url);
			driver.manage().window().maximize();
			
			
		}
		
		if(browserName.equalsIgnoreCase("edge")) {
			driver= new EdgeDriver();
			driver.get(url);
			driver.manage().window().maximize();
			
			
		}
	}
	
	public static void acceptSimpleAlert() {
		driver.switchTo().alert().accept();
	}
	
	@AfterMethod(alwaysRun=true)
	public static void closeBrowser() {
		driver.quit();
	}
	
}
