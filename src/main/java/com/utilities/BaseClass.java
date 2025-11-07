package com.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.pages.LoginPage;

public class BaseClass {

	public static WebDriver driver ;
	public LoginPage lp;
	@BeforeMethod
	public void setUp() throws Exception
	{
		
		String brName=ReadProperty.readProperties("browser");
		//System.out.println(brName);
		if (brName.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (brName.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (brName.equals("ie")) {
			driver = new InternetExplorerDriver();
		} else {
			System.out.println("Invalid Browser !!!");
		}

		String URL=ReadProperty.readProperties("url");
		driver.get(URL);
		 lp= new LoginPage(driver);
	}
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
}
