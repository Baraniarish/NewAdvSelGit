package testCases;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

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

public class CreateCampaignWithExptdDate {

	public static void main(String[] args) throws Throwable {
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
		Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		sim.format(date);
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 41);
		String dterqird=sim.format(cal.getTime());
		//create Campaign
		 FileInputStream fis1=new FileInputStream("./src/test/resources/TestData1.xlsx");
			Workbook wb=WorkbookFactory.create(fis1);
			Sheet sh=wb.getSheet("Sheet1");
			Row r=sh.getRow(1);
			String campname=r.getCell(2).getStringCellValue();
			String size=r.getCell(3).getStringCellValue();
			System.out.println(campname);
			System.out.println(size);
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(campname);
		WebElement tgtsize=driver.findElement(By.name("targetSize"));
		tgtsize.clear();
		tgtsize.sendKeys(size);
		driver.findElement(By.name("expectedCloseDate")).sendKeys(dterqird);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
	}

}
