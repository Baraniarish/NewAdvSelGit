package Product;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import genericUtilities.ExcelFileUtility;
import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import genericUtilities.javaUtility;

public class ProductTest {
	
	public WebDriver driver;
	@Test(groups="regression")
	public void toCreateProduct() throws EncryptedDocumentException, IOException, InterruptedException
	{
		PropertiesFileUtility putil=new PropertiesFileUtility();
		ExcelFileUtility eutil=new ExcelFileUtility();
		javaUtility jutil=new javaUtility();
		WebDriverUtility wutil=new WebDriverUtility();
		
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
	}

}
