package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException{
		//Step 1
		FileInputStream fil = new FileInputStream("C:\\Java_Pavan_Sir\\selenuumwebdriver\\SeleniumBasic\\facebook.xlsx");
		//Step 2
		Workbook wb = WorkbookFactory.create(fil);
		//Step3
		Sheet sh =wb.getSheet("Sheet1");
		Row row = sh.getRow(1);
		String URL = row.getCell(0).getStringCellValue();
		String UN = row.getCell(1).getStringCellValue();
		String PW = row.getCell(2).getStringCellValue();
		System.out.println(URL);
		System.out.println(UN);
		System.out.println(PW);
		
		
		
		
		
		

	}

}
