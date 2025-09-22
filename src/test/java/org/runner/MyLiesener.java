package org.runner;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class MyLiesener implements ITestListener {
	
	public ExtentSparkReporter  sparkReporter;
	public ExtentReports extent;
	public ExtentTest eTest;
	
	public void onStart(ITestContext context) {
		System.out.println("Test exceqution start");
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/myReport.html");
		sparkReporter.config().setDocumentTitle("Automation Report");
		sparkReporter.config().setReportName("Functional Report");
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("System Name", "Demo");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Test name", "Dinesh");
		extent.setSystemInfo("Browser Name", "Chrome");
		
	}

	public void onTestStart(ITestResult result) {
		System.out.println("Test is started");

	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("Test is success");
		ExtentTest test = extent.createTest(result.getName());
		test.log(Status.PASS, "Test Case passed: "+ result.getName());

	}

	public void onTestFailure(ITestResult result) {
		System.out.println("Test is failed");
		ExtentTest test = extent.createTest(result.getName());
		test.log(Status.FAIL, "Test result are Failed :" + result.getName());
		test.log(Status.FAIL, "Test result are Failed :" + result.getThrowable());
		
	}

	public void onTestSkipped(ITestResult result) {
		System.out.println("Test is Skipped");
		ExtentTest test2 = extent.createTest(result.getName());
		test2.log(Status.SKIP, "Test result are Failed :" + result.getName());

	}

	public void onFinish(ITestContext context) {
		System.out.println("Test is finished");
		extent.flush();

	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub

	}

}
