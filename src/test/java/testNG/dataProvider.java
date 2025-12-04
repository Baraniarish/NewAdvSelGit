package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;


public class dataProvider {
	@Test(dataProvider="loginDetails")
	public void login(String username,String password)
	{
		System.out.println(username+"-----"+password);
	}
 @DataProvider
public Object[][] loginDetails()
{
	Object[][] obja=new Object[3][2];
	obja[0][0]="Dhoni";
	obja[0][1]="Dhoni7";
	obja[1][0]="Virat";
	obja[1][1]="Virat18";
	obja[2][0]="Rohit";
	obja[2][1]="Rohit45";
	return obja;
	
}
}
