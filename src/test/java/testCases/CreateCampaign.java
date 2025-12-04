package testCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaign {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions settings=new ChromeOptions();
		 Map <String, Object> prefs=new HashMap<>();
		 prefs.put("profile.password_manager_leak_detection", false);
		WebDriver driver= new ChromeDriver(settings);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Login
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		//Create Campaign
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("BRNew1");
		WebElement size=driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys("50");
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
	//Validation
		WebElement toastmsg=driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg=toastmsg.getText();
		if(msg.contains("BRNew1"))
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
