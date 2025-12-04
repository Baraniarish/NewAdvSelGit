package testNG;

import org.testng.Assert;

public class RetryListener {
@org.testng.annotations.Test(retryAnalyzer=listenerUtility.RetryJavaListener.class)
public void bank()

{
	System.out.println("Invoice Test");
	Assert.assertEquals("hdfc","hfdc");	
}
}
