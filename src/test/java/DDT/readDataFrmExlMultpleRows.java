package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class readDataFrmExlMultpleRows {

	public static void main(String[] args) throws Throwable, IOException {
		// TODO Auto-generated method stub
		FileInputStream fis=new FileInputStream("C:/Users/arish/Desktop/Barani/TestData1.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Mobile");
		int rowcount=sh.getLastRowNum();
		for(int i=1;i<=rowcount;i++) 
		{
		String prodcategory=sh.getRow(i).getCell(0).getStringCellValue();
		String prodname=sh.getRow(i).getCell(1).getStringCellValue();
		System.out.println(prodcategory+"  "+prodname);
	}

}
}
