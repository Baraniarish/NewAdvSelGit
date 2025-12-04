package listenerUtility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryJavaListener implements IRetryAnalyzer{

	int count=0;
	int limit=5;
	@Override
	public boolean retry(ITestResult result) 
	{
		// TODO Auto-generated method stub
		if(count<limit)
		{
			count++;
		return false;
	}
return false;
   }	
}
