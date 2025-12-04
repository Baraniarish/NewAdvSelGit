package testNG;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HardAssertion {
	@Test
	public void login()
	{
		String expTitle="Facebook";
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String actTitle=driver.getTitle();
		Reporter.log(actTitle,true);
		//Assert.assertEquals(expTitle,actTitle);
		//System.out.println("Step1");
		//System.out.println("Step2");
		
	}

}
