package genericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementation implements ITestListener {
	
	// to get all in method (globally)
	
	JavaUtility jUtil = new JavaUtility(); // to provide screenshot name unique using date and time
	String datetimestamp = jUtil.getCalendarDetails("dd-MM-YYYY hh-mm-ss");
	ExtentReports reports; // to create a empty report
	ExtentTest test;
	

	@Override
	public void onTestStart(ITestResult result) {
	String methodname = result.getMethod().getMethodName();
	System.out.println(methodname+ " - On Test Start Executed");
	
	// Creating a field in Extent Reports
	     test = reports.createTest(methodname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodname = result.getMethod().getMethodName();
		System.out.println(methodname+ " - On Test Success Executed");
		
		// Logging the status as PASS
		test.log(Status.PASS, methodname+ "- sucessfully executed");
	}

	
	@Override
	public void onTestFailure(ITestResult result) {
		String methodname = result.getMethod().getMethodName();
		System.out.println(methodname+ " - On Test Failure Executed");
		
		//Logging the Status as FAIL
		 test.log(Status.FAIL, methodname+ " - Failed");
		 test.log(Status.INFO, result.getThrowable());
		
		// capturing the screenshot when it fails 
        String screenShotName = methodname+  " - " + datetimestamp;
		SeleniumUtility sUtil = new SeleniumUtility();
		try {
			String path = sUtil.captureScreenshot(BaseClass.sDriver, screenShotName);
			test.addScreenCaptureFromPath(path);   // to attach the screenshot  to the report
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}

	
	@Override
	public void onTestSkipped(ITestResult result) {
		String methodname = result.getMethod().getMethodName();
		System.out.println(methodname+ " - On Test Skipped Executed");
        
		// logging the Status as Skip
		test.log(Status.SKIP, methodname+ " -  Skipped");
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("  On Starts Executed");
		
		// Configuration of Extent Reports
		
		ExtentSparkReporter reporter = new ExtentSparkReporter(".\\Extent Report\\report-"+datetimestamp+".html");
		reporter.config().setDocumentTitle("Extent Report");  // title name
		reporter.config().setReportName("VTiger Report");  // name of the repoort
		reporter.config().setTheme(Theme.DARK); 
		
		// Generate empty Report

		reports = new ExtentReports();
		reports.attachReporter(reporter);  // to add the configuaration to empty report
		reports.setSystemInfo("Base URL", "http://localhost:8888/");
		reports.setSystemInfo("Base Platform", "Windows");
		reports.setSystemInfo("Base Browser", "Chrome");
		reports.setSystemInfo("Test Engineer", "Supritha");
		
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println(" On finish Executed");
		
		// Flushing the report
		
		reports.flush();
	}
}
