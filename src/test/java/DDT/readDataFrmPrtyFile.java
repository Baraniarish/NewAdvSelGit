package DDT;

import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class readDataFrmPrtyFile {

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
 }


}
 

