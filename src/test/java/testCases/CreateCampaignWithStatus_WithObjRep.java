package testCases;

import org.openqa.selenium.WebDriver;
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

public class CreateCampaignWithStatus_WithObjRep {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		PropertiesFileUtility putil = new PropertiesFileUtility();
		ExcelFileUtility eutil = new ExcelFileUtility(); 
		javaUtility jutil = new javaUtility();
		WebDriverUtility wutil = new WebDriverUtility();
		
		String BROWSER = putil.toReadDataFromPropertiesFile("Browser");
		String URL = putil.toReadDataFromPropertiesFile("Url");
		String USERNAME = putil.toReadDataFromPropertiesFile("Username"); 
		String PASSWORD = putil.toReadDataFromPropertiesFile("Password"); 
		// Read data from excel 
		String campname = eutil.toreadDatafromExcelFile("Campaign", 1, 2);
		String size = eutil.toreadDatafromExcelFile("Campaign", 1, 3); 
		String status = eutil.toreadDatafromExcelFile("Campaign", 1, 4); 
		WebDriver driver = null; 
		if (BROWSER.equals("Edge"))
		{ 
			driver = new EdgeDriver();
		} else if (BROWSER.equals("Chrome")) 
		{ 
			driver = new ChromeDriver(); 
		} 
		else if (BROWSER.equals("Firefox")) 
		{
			driver = new FirefoxDriver(); 
			}
		// login action 
		driver.manage().window().maximize(); 
		wutil.waitForPageToLoad(driver); 
		driver.get(URL); 
		LoginPage lp=new LoginPage(driver); 
		lp.getUN().sendKeys(USERNAME);
		lp.getPW().sendKeys(PASSWORD); lp.getLoginBtn().click(); 
		// create campaign
		HomePage hp=new HomePage(driver);
		hp.getCreatecampaignBtn().click(); 
		CampaignPage cp=new CampaignPage(driver);
		cp.getCampaignNameTF().sendKeys(campname+jutil.getRandomNumber()); 
		cp.getCampaignStatusTF().sendKeys(status); 
		cp.getTargetSizeTF().clear();
		cp.getTargetSizeTF().sendKeys(size); 
		cp.getCreateCampaignSubmitBtn().click(); 
		// validation
		wutil.waitForVisibilityOfElement(driver, hp.getToastmsg()); 
		String msg = hp.getToastmsg().getText(); 
		if (msg.contains(campname)) 
		{ 
			System.out.println("campaign created"); 
		} 
		else 
		{
			System.out.println("campaign not created");
		} 
		hp.getCloseMsg().click(); 
		// logout 
		hp.getUserIcon().click(); 
		hp.getLogOutBtn().click();
		driver.quit(); 
		}
	}

