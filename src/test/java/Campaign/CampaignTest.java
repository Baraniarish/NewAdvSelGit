package Campaign;

import BaseTest.BaseClass;
import genericUtilities.ExcelFileUtility;
import genericUtilities.javaUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

//@Listeners(listenerUtility.ListenerImplementation.class)
@Listeners(ExtentReport.ExtentReport.class)
public class CampaignTest extends BaseClass {
	@Test(groups="smoke")
	public void toCreateCampaign() throws EncryptedDocumentException, IOException
	{
		ExcelFileUtility eutil = new ExcelFileUtility(); 
		javaUtility jutil=new javaUtility();
		//Create Campaign
		 
		 HomePage hp=new HomePage(driver);
		 CampaignPage cp=new CampaignPage(driver);
		 hp.getCreatecampaignBtn().click();
		 wutil.waitForPageToLoad(driver);
		 String campname=eutil.toreadDatafromExcelFile("Sheet1", 1, 2);
		 String size=eutil.toreadDatafromExcelFile("Sheet1", 1, 3);
		 //enter mandatory fields
		 cp.getCampaignNameTF().sendKeys(campname+jutil.randomAlphabets());
		 cp.getTargetSizeTF().sendKeys(size);
		 cp.getCreateCampaignSubmitBtn().click();
	//Validation
		
		WebElement toastmsg=driver.findElement(By.xpath("//div[@role='alert']"));
		wutil.waitForVisibilityOfElement(driver, toastmsg);
		String msg = hp.getToastmsg().getText();
		Assert.assertTrue(msg.contains(campname));
		/*if(toastmsg.getText().contains(campname))
		{
			System.out.println("Campaign Created");
		}
		else
		{
			System.out.println("Campaign not created");
		}*/
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();
	}
	@Test(groups="regression")
	public void toCreateCampaignWithExptdDateTest() throws EncryptedDocumentException, IOException 
	{
		ExcelFileUtility eutil = new ExcelFileUtility(); 
		javaUtility jutil=new javaUtility();
		
		 String reqdate=jutil.togetRequiredDate(30);
			
			//create Campaign
			String campname=eutil.toreadDatafromExcelFile("Sheet1", 1, 2);
			String size=eutil.toreadDatafromExcelFile("Sheet1", 1, 3);
			
			driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
			wutil.waitForPageToLoad(driver);
			driver.findElement(By.name("campaignName")).sendKeys(campname+jutil.randomAlphabets());
			WebElement tgtsize=driver.findElement(By.name("targetSize"));
			tgtsize.clear();
			tgtsize.sendKeys(size);
			driver.findElement(By.name("expectedCloseDate")).sendKeys(reqdate);
			driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		
	}
	@Test(groups="smoke")
	public void toCreateCampaignWithStatus() throws EncryptedDocumentException, IOException
	{
	
		ExcelFileUtility eutil = new ExcelFileUtility(); 
		javaUtility jutil=new javaUtility();
		
		String campname = eutil.toreadDatafromExcelFile("Campaign", 1, 2);
		String size = eutil.toreadDatafromExcelFile("Campaign", 1, 3); 
		String status = eutil.toreadDatafromExcelFile("Campaign", 1, 4);
		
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
		Assert.assertTrue(msg.contains(campname));
		/*if (msg.contains(campname)) 
		{ 
			System.out.println("campaign created"); 
		} 
		else 
		{
			System.out.println("campaign not created");
		} */
		hp.getCloseMsg().click();
		
	}
	
}
