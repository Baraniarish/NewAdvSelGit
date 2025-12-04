package testCases;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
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

public class CreateProduct {

	public static void main(String[] args) throws InterruptedException, Throwable, IOException {
		// TODO Auto-generated method stub
		FileInputStream fis=new FileInputStream("./src/test/resources/Commondata.properties");
		Properties prop=new Properties();
		prop.load(fis);

		String BROWSER=prop.getProperty("Browser");
		String URL=prop.getProperty("Url");
		String USERNAME=prop.getProperty("Username");
		String PASSWORD=prop.getProperty("Password");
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
		 
		 FileInputStream fis1=new FileInputStream("C:/Users/arish/Desktop/Barani/TestData1.xlsx");
			Workbook wb=WorkbookFactory.create(fis1);
			Sheet sh=wb.getSheet("Product");
			Row r=sh.getRow(1);
			String prodname=r.getCell(1).getStringCellValue();
			String qty=r.getCell(2).getStringCellValue();
			String price=r.getCell(3).getStringCellValue();
			System.out.println(prodname);
			System.out.println(qty);
			System.out.println(price);
		
		Random ran=new Random();
		int rand=ran.nextInt(500);
		
		driver.findElement(By.linkText("Products")).click();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//span[contains(text(),'Add Product')]")).click();
		
		driver.findElement(By.xpath("//input[@name='productName']")).sendKeys(prodname+rand);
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
		Select v2=new Select(e4);
		v2.selectByIndex(3);
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();
			
	//Logout
		driver.findElement(By.className("user-icon")).click();
		driver.findElement(By.xpath("//div[contains(text(),'Logout')]")).click();
		
	}

}
