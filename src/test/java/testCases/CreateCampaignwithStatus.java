package testCases;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignwithStatus {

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
//createCampaign
		 
		 driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		 driver.findElement(By.name("campaignName")).sendKeys("NewYear");
		 driver.findElement(By.name("campaignStatus")).sendKeys("pass");
		 WebElement target = driver.findElement(By.name("targetSize"));
		 target.clear();
		 target.sendKeys("20");
		 driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		 //validation
		 WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.visibilityOf(toastmsg));
		 String msg=toastmsg.getText();
		 if(msg.contains("NewYear"))
		 {
		 System.out.println("campaign created");
		 }
		 else {
		 System.out.println("campaign not created");
		 }
		 driver.findElement(By.xpath("//button[@aria-label='close']")).click();
		 //logout
		 WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		 Actions act=new Actions(driver);
		 act.moveToElement(icon).perform();
		 driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
		 driver.quit();
			 
	}

}
