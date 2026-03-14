package practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchingDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException { 
		FileInputStream fis = new FileInputStream("C:\\Users\\Shravani R\\Desktop\\Data.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("cars");
		Row r = sh.getRow(3);
		Cell c = r.getCell(2);
	     String value = c.getStringCellValue();
//	     double value = c.getNumericCellValue();		
	     System.out.println(value);
		
        
	}

}
