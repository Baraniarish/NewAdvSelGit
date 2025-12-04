package listenerUtility;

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
import BaseTest.BaseClass;

import org.testng.ITestListener;



public class ListenerImplementation implements ISuiteListener,ITestListener {
	
	@Override
	 public void onStart(ISuite suite)
	{
		Reporter.log("report config",true);
	}
	@Override
	public void onFinish(ISuite suite)
	{
		Reporter.log("report backup",true);
	}
	@Override
	public void onTestStart(ITestResult result)
	{
		Reporter.log("==="+result.getMethod().getMethodName()+"Started====",true);
	}
	@Override
	public void onTestSuccess(ITestResult result)
	{
		Reporter.log("==="+result.getMethod().getMethodName()+"Success====",true);
	}
	@Override
	public void onTestFailure(ITestResult result)
	{
		String testname=result.getMethod().getMethodName();
		
		Date d=new Date();
		String newDate=d.toString().replace(":","_").replace(" ","_");
		
		TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
		ts.getScreenshotAs(OutputType.FILE);
		File src=ts.getScreenshotAs(OutputType.FILE);
        File dest=new File("./Screenshot/"+testname+""+newDate+".png");
        try
        {
        	FileHandler.copy(src, dest);
        }
        catch(IOException e)
        {
		e.printStackTrace();
        }
		Reporter.log("==="+result.getMethod().getMethodName()+"Failed====",true);
	}
	@Override
	public void onTestSkipped(ITestResult result)
	{
		Reporter.log("==="+result.getMethod().getMethodName()+"Skipped====",true);
	}
}

