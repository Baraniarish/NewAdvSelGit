package testCases;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericUtilities.ExcelFileUtility;
import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import genericUtilities.javaUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class CreateCampaignWithExptdDate_withObjRep {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		
		PropertiesFileUtility putil=new PropertiesFileUtility();
		ExcelFileUtility eutil=new ExcelFileUtility();
		javaUtility jutil=new javaUtility();
		WebDriverUtility wutil=new WebDriverUtility();
		
		String BROWSER=putil.toReadDataFromPropertiesFile("Browser");
		String URL=putil.toReadDataFromPropertiesFile("Url");
		String USERNAME=putil.toReadDataFromPropertiesFile("Username");
		String PASSWORD=putil.toReadDataFromPropertiesFile("Password");
		 WebDriver driver=null;
		 if(BROWSER.equals("chrome"))
		 {
			 ChromeOptions settings=new ChromeOptions();
			 Map <String, Object> prefs=new HashMap<>();
			 prefs.put("profile.password_manager_leak_detection", false);
			 driver=new ChromeDriver(settings);
		 }
		 else if(BROWSER.equals("edge"))
		 {
			 driver=new EdgeDriver();
		 }
		 else if (BROWSER.equals("firefox"))
		 {
			 driver=new FirefoxDriver();
		 }
		 driver.manage().window().maximize();
		 wutil.waitForPageToLoad(driver);
		 driver.get(URL);
		 LoginPage lp=new LoginPage(driver);
		 lp.getUN().sendKeys(USERNAME);
		 lp.getPW().sendKeys(PASSWORD);
		 lp.getLoginBtn().click();
		 String reqdate=jutil.togetRequiredDate(30);
	
		//create Campaign
		String campname=eutil.toreadDatafromExcelFile("Sheet1", 1, 2);
		String size=eutil.toreadDatafromExcelFile("Sheet1", 1, 3);
		
		CampaignPage cp=new CampaignPage(driver);
		HomePage hp=new HomePage(driver);
		hp.getCreatecampaignBtn().click();
		cp.getCampaignNameTF().sendKeys(campname+jutil.randomAlphabets());
		cp.getTargetSizeTF().sendKeys(size);
		Thread.sleep(2000);
		cp.getExpectedCloseDateTF().sendKeys(reqdate);
		cp.getCreateCampaignSubmitBtn().click();
	}

}
