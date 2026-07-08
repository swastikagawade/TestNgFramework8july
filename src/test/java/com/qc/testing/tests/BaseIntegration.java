package com.qc.testing.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;

import com.qc.testing.utilis.TestUtil;

public class BaseIntegration {
	
	WebDriver driver;
	Properties prop;
	WebElement email,password,signin,logout;
	String tName;
	TestUtil test = new TestUtil();
	
	@BeforeSuite
	public void dosetup() throws IOException {
		prop = test.readprop();
		if(prop.getProperty("browser").equals("chrome")) {
			driver = new ChromeDriver();
		}else if(prop.getProperty("browser").equals("edge")) {
			driver = new EdgeDriver();
		}else {
			driver = new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.get(prop.getProperty("siteUrl"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@DataProvider
	public Object [][]logindata() throws IOException{
		return test.readExcelData("Sheet1");
	}
		@AfterSuite
		public void tearDown() {
			driver.close();
		}
			
		
	

}
