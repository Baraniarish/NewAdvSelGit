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

public class CreateCampaignWithStatusUtility {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		//Login
		PropertiesFileUtility putil = new PropertiesFileUtility();
		ExcelFileUtility eutil = new ExcelFileUtility(); 
		javaUtility jutil = new javaUtility();
		WebDriverUtility wutil = new WebDriverUtility();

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
		
		//Create Campaign
		 
		 String campname=eutil.toreadDatafromExcelFile("Sheet1", 1, 2);
		 String target=eutil.toreadDatafromExcelFile("Sheet1", 1, 3);
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(campname+jutil.getRandomNumber());
		WebElement size=driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys(target);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
	//Validation
		WebElement toastmsg=driver.findElement(By.xpath("//div[@role='alert']"));
		wutil.waitForVisibilityOfElement(driver, toastmsg);
		String msg=toastmsg.getText();
		if(msg.contains(campname))
		{
			System.out.println("Campaign Created");
		}
		else
		{
			System.out.println("Campaign not created");
		}
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();
		}

}
