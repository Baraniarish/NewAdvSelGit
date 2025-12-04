package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

public class SoftAssert1 {
	public void login()
	{
		String expTitle="Facebook";
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String actTitle=driver.getTitle();
		
		SoftAssert soft=new SoftAssert();
		soft.assertEquals(expTitle,actTitle);
		System.out.println("Step1");
		System.out.println("Step2");
		soft.assertAll();
}
}