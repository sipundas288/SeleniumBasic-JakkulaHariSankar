package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataInExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//Step 1
		FileInputStream fil = new FileInputStream("C:\\Java_Pavan_Sir\\selenuumwebdriver\\SeleniumBasic\\facebook.xlsx");
		//Step 2
		Workbook wb = WorkbookFactory.create(fil);
		//Step 3
		Sheet sh = wb.getSheet("Sheet1");
		//Step 4
		Row row = sh.getRow(1);
		//Step 5
		Cell cell = row.createCell(8);
		//Step 6
		cell.setCellValue("Passing");
		//Step7
		FileOutputStream fos = new FileOutputStream("C:\\Java_Pavan_Sir\\selenuumwebdriver\\SeleniumBasic\\facebook.xlsx");
		wb.write(fos);
		wb.close();
		

	}

}
