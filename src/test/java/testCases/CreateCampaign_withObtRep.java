package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


import genericUtilities.ExcelFileUtility;
import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import genericUtilities.javaUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class CreateCampaign_withObtRep {
	
	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		//Login
		PropertiesFileUtility putil = new PropertiesFileUtility();
		ExcelFileUtility eutil = new ExcelFileUtility(); 
		javaUtility jutil=new javaUtility();
		WebDriverUtility wutil = new WebDriverUtility();

		String BROWSER=putil.toReadDataFromPropertiesFile("Browser");
		String URL=putil.toReadDataFromPropertiesFile("Url");
		String USERNAME=putil.toReadDataFromPropertiesFile("Username");
		String PASSWORD=putil.toReadDataFromPropertiesFile("Password");
		WebDriver driver=null;
		 if(BROWSER.equals("chrome"))
		 {
			 driver=new ChromeDriver();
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
		
		//Create Campaign
		 
		 HomePage hp=new HomePage(driver);
		 CampaignPage cp=new CampaignPage(driver);
		 hp.getCreatecampaignBtn().click();
		 wutil.waitForPageToLoad(driver);
		 String campname=eutil.toreadDatafromExcelFile("Sheet1", 1, 2);
		 String size=eutil.toreadDatafromExcelFile("Sheet1", 1, 3);
		 //enter mandatory fields
		 cp.getCampaignNameTF().sendKeys(campname+jutil.randomAlphabets());
		 cp.getTargetSizeTF().sendKeys(size);
		 cp.getCreateCampaignSubmitBtn().click();
	//Validation
		
		WebElement toastmsg=driver.findElement(By.xpath("//div[@role='alert']"));
		wutil.waitForVisibilityOfElement(driver, toastmsg);
		if(toastmsg.getText().contains(campname))
		{
			System.out.println("Campaign Created");
		}
		else
		{
			System.out.println("Campaign not created");
		}
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();
        driver.quit();
}
}