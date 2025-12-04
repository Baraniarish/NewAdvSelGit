package testCases;

import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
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

public class CreateProduct_Utilities {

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
			 driver.get(URL);
			 driver.findElement(By.id("username")).sendKeys(USERNAME);
			 driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
			 driver.findElement(By.xpath("//button[text()='Sign In']")).click();
			 
				
			   eutil.toreadDatafromExcelFile("Product", 1, 0);
				String prodname=eutil.toreadDatafromExcelFile("Product", 1, 0);
				String qty=eutil.toreadDatafromExcelFile("Product",1, 1);
				String price=eutil.toreadDatafromExcelFile("Product", 1, 2);
			
			
			driver.findElement(By.linkText("Products")).click();
			Thread.sleep(5000);
			
			driver.findElement(By.xpath("//span[contains(text(),'Add Product')]")).click();
			
			driver.findElement(By.xpath("//input[@name='productName']")).sendKeys(prodname+jutil.randomAlphabets());
			WebElement e1=driver.findElement(By.name("productCategory"));
			Select v1=new Select(e1);
			v1.selectByIndex(2);
			WebElement e2=driver.findElement(By.name("quantity"));
			e2.clear();
			e2.sendKeys(qty);
			WebElement e3=driver.findElement(By.name("price"));
			e3.clear();
			e3.sendKeys(price);
			WebElement e4=driver.findElement(By.name("vendorId"));
			wutil.select(e4, 3);
			driver.findElement(By.xpath("//button[text()='Add']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@aria-label='close']")).click();
				
		//Logout
			driver.findElement(By.className("user-icon")).click();
			driver.findElement(By.xpath("//div[contains(text(),'Logout')]")).click();
			
	}

}
