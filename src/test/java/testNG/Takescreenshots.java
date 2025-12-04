package testNG;


import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;
import java.util.Date;

public class Takescreenshots {
	
	@Test 
	public void login() throws IOException
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();
		
		Date d=new Date();
		String newDate=d.toString().replace(":","_").replace(" ","_");
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		ts.getScreenshotAs(OutputType.FILE);
		File src=ts.getScreenshotAs(OutputType.FILE);
        File dest=new File("./Screenshot/ScrnShot_"+newDate+".png");
		FileHandler.copy(src, dest);
		driver.close();

}
}
