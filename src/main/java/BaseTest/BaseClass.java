package BaseTest;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;

public class BaseClass {
	
	public PropertiesFileUtility putil = new PropertiesFileUtility();
	public WebDriverUtility wutil = new WebDriverUtility();
	public WebDriver driver=null;
	public static WebDriver sdriver=null;//for listener purpose
		
	@BeforeSuite(groups={"smoke","regression"})
	public void beforeSuite()
	{
		Reporter.log("DB Opened",true);
	}
	//@Parameters("BROWSER")
	@BeforeClass(groups={"smoke","regression"})
	public void beforeClass(String BROWSER) throws Throwable
	{
		//String BROWSER=putil.toReadDataFromPropertiesFile("Browser");
		String BROWSER=System.getProperty("Browser");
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
		 sdriver=driver;
		 Reporter.log("Launched Browser",true);
		
	}
	@BeforeMethod(groups={"smoke","regression"})
	public void beforeMethod() throws Throwable
	{
		String URL=putil.toReadDataFromPropertiesFile("Url");
		String USERNAME=putil.toReadDataFromPropertiesFile("Username");
		String PASSWORD=putil.toReadDataFromPropertiesFile("Password");
		 driver.manage().window().maximize();
		 wutil.waitForPageToLoad(driver);
		 driver.get(URL);
		 
		 LoginPage lp=new LoginPage(driver);
		 lp.getUN().sendKeys(USERNAME);
		 lp.getPW().sendKeys(PASSWORD);
		 lp.getLoginBtn().click();
		 Reporter.log("LoggedIn",true);
	}
	@AfterMethod(groups={"smoke","regression"})
	public void afterMethod()
	{
		HomePage hp=new HomePage(driver);
		WebElement icon=hp.getUserIcon();
		wutil.mouseHoverOnWebElement(driver, icon);
		hp.getLogOutBtn().click();
	
		Reporter.log("Logged Out",true);
	}
	
	@AfterClass(groups={"smoke","regression"})
	public void afterClass()
	{
		driver.quit();
		Reporter.log("Browser Closed",true);
	}
   @AfterSuite(groups={"smoke","regression"})
   public void afterSuite()
   {
	Reporter.log("DB Closed",true);
   }
}
