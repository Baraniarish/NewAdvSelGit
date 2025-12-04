package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class InvocationCount {
	
	@Test(invocationCount=3)
	
	public void add()
	{
		Reporter.log("add",true);
	}
	

}
