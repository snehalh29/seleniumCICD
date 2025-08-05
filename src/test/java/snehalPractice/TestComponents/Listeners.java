package snehalPractice.TestComponents;

import org.testng.ITestListener;

import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import snehalPractice.Resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener
{
	
	ExtentTest test;
	ExtentReports extent = ExtentReporterNG.getReportObject();
	//ThreadLocal<ExtentTest> extentTest = new ThreadLocal();
	@Override
	public void onTestStart(ITestResult result)
	{
		test = extent.createTest(result.getMethod().getMethodName());
		//test.set(test);  //unique thread id
	}
	
	@Override
	public void onTestSuccess(ITestResult result)
	{
		test.log(Status.PASS, "Test Passed");
	}
	
	@Override
	public void onTestFailure(ITestResult result)
	{
		String filepath = null;
		test.fail(result.getThrowable());
		
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e)
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			 filepath = getScreenshot(result.getMethod().getMethodName(),driver);
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		test.addScreenCaptureFromPath(filepath,result.getMethod().getMethodName());
	

	}
	
	@Override
	public void onTestSkipped(ITestResult result)
	{
		//extent.createTest(path);
	}
	
	/*public void onTestFinish(ITestResult result)
	{
		
		test
	}*/
	
}
