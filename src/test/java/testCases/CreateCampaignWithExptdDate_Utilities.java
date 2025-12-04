package testCases;

import java.util.HashMap;
import java.util.Map;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericUtilities.ExcelFileUtility;
import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import genericUtilities.javaUtility;

public class CreateCampaignWithExptdDate_Utilities {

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
		 driver.findElement(By.id("username")).sendKeys(USERNAME);
		 driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		 driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		 String reqdate=jutil.togetRequiredDate(30);
	
		//create Campaign
		String campname=eutil.toreadDatafromExcelFile("Sheet1", 1, 2);
		String size=eutil.toreadDatafromExcelFile("Sheet1", 1, 3);
		
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		wutil.waitForPageToLoad(driver);
		driver.findElement(By.name("campaignName")).sendKeys(campname+jutil.randomAlphabets());
		WebElement tgtsize=driver.findElement(By.name("targetSize"));
		tgtsize.clear();
		tgtsize.sendKeys(size);
		driver.findElement(By.name("expectedCloseDate")).sendKeys(reqdate);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
	}

}
