package com.qc.testing.utilis;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.qc.testing.tests.BaseIntegration;

@SuppressWarnings("unused")
public class TestNgReportGenerator implements ITestListener {

	ExtentReports extent = TestNgReportConfig.getReportObject();
	ExtentTest test;
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}

	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, "Test case passed");
	}

	public void onTestFailure(ITestResult result) {
		extentTest.get().log(Status.FAIL, "due to assertion failure");
		
	}

	public void onTestSkipped(ITestResult result) {
		extentTest.get().log(Status.SKIP, "skipped test cases");
	}

	public void onFinish(ITestContext context) {
		extent.flush();
	}
}

