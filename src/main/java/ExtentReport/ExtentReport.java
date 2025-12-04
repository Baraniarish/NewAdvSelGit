package ExtentReport;
import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import BaseTest.BaseClass;

import org.testng.ITestListener;
	
	public class ExtentReport implements ISuiteListener,ITestListener {
		
		public ExtentSparkReporter spark;
		public ExtentReports report;
		public ExtentTest test;
		
		@Override
		 public void onStart(ISuite suite)
		
		{
			Date d=new Date();
			String newDate=d.toString().replace(":","_").replace(" ","_");
			
			
			spark=new ExtentSparkReporter("./AdvanceReport/report_"+newDate+".html");
			spark.config().setDocumentTitle("Ninza CRM Test Suite Report");
			spark.config().setReportName("CRM Report");
			spark.config().setTheme(Theme.DARK);
			Reporter.log("report config",true);
			
			report=new ExtentReports();
			report.attachReporter(spark);
			report.setSystemInfo("Browser","Chrome");
			report.setSystemInfo("OS","Windows11");
		}
		@Override
		public void onFinish(ISuite suite)
		{
			report.flush();
			Reporter.log("report backup",true);
		}
		@Override
		public void onTestStart(ITestResult result)
		{
		
			test=report.createTest(result.getMethod().getMethodName());
			test.log(Status.INFO,"==="+result.getMethod().getMethodName()+"Started====");
		}
		@Override
		public void onTestSuccess(ITestResult result)
		{
			test.log(Status.PASS,"==="+result.getMethod().getMethodName()+"Success====");
		}
		@Override
		public void onTestFailure(ITestResult result)
		{
			String testname=result.getMethod().getMethodName();
			
			Date d=new Date();
			String newDate=d.toString().replace(":","_").replace(" ","_");
			
			TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
			ts.getScreenshotAs(OutputType.FILE);
			String temp=ts.getScreenshotAs(OutputType.BASE64);
			test.addScreenCaptureFromBase64String(temp);
	      
			test.log(Status.FAIL,"==="+result.getMethod().getMethodName()+"FAILED====");
		}
		@Override
		public void onTestSkipped(ITestResult result)
		{
			test.log(Status.SKIP,"==="+result.getMethod().getMethodName()+"SKIPPED====");
		}
	}

