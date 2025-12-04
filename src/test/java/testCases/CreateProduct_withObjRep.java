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
import org.openqa.selenium.support.ui.Select;

import genericUtilities.ExcelFileUtility;
import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import genericUtilities.javaUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.ProductPage;

public class CreateProduct_withObjRep {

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
			 
			 LoginPage lp=new LoginPage(driver);
			 driver.manage().window().maximize();
			 driver.get(URL);
			 lp.getUN();
			 lp.getPW();
			 lp.getLoginBtn();
			 
			 ProductPage pp=new ProductPage(driver);				
			   eutil.toreadDatafromExcelFile("Product", 1, 0);
			   String prodname=eutil.toreadDatafromExcelFile("Product", 1, 0);
			   String qty=eutil.toreadDatafromExcelFile("Product",1, 1);
			   String price=eutil.toreadDatafromExcelFile("Product", 1, 2);
			  pp.getAddProdButton().click();
			
			driver.findElement(By.linkText("Products")).click();
			Thread.sleep(5000);
			driver.findElement(By.xpath("//span[contains(text(),'Add Product')]")).click();
			pp.getProductName().sendKeys(prodname+jutil.randomAlphabets());
			WebElement e1=pp.getProdCategory();
			Select v1=new Select(e1);
			v1.selectByIndex(2);
			WebElement e2=pp.getQuantity();
			e2.clear();
			e2.sendKeys(qty);
			WebElement e3=pp.getPrice();
			e3.clear();
			e3.sendKeys(price);
			WebElement e4=pp.getVendorId();
			wutil.select(e4, 3);
		    pp.getAddProdButton().click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@aria-label='close']")).click();
				
		//Logout
			HomePage hp=new HomePage(driver);
			hp.getLogOutBtn();
			
			
	}
	}


