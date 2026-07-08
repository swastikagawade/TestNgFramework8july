package com.qc.testing.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qc.testing.utilis.Constants;
import com.qc.testing.utilis.Locators;

public class LoginClass extends BaseIntegration{

	@BeforeMethod
	public void locateElement() {
		email = driver.findElement(By.xpath(Locators.emailloc));
		email.clear();
		password = driver.findElement(By.xpath(Locators.passloc));
		
		password.clear();
		signin = driver.findElement(By.xpath(Locators.signinloc));
	}
	
	@Test(dataProvider="logindata")
	public void dologin(String testName,String uName,String uPass) {
		tName = testName;
		email.sendKeys(uName);
		password.sendKeys(uPass);
		signin.click();
}
	@AfterMethod
	public void doAssert() throws InterruptedException {
		String actResult = driver.getTitle();
		if(tName.equals("both are valid")) {
			Assert.assertEquals(actResult, Constants.expDashboardTitle);
			dologout();

		}else {
			Assert.assertEquals(actResult, Constants.expLoginTitle);
			Thread.sleep(2000);

		}
		
	}
	
	public void dologout() {
		logout = driver.findElement(By.id("hlogout"));
		logout.click();
	}
		
}
