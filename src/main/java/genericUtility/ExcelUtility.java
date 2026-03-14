package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * This is the utility class which deals with Excel file
 * @author Shravani R
 * @version 04-2-26
 */

public class ExcelUtility {
	/**
	 * This  a generic method to fetch the single cell data from excel
	 * @param sheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String getSingleCellDataFromExcel(String sheetName , int rowIndex , int cellIndex) throws EncryptedDocumentException, IOException{
		FileInputStream fis = new FileInputStream(IPathUtility.excelPath);
		Workbook wb = WorkbookFactory.create(fis);
		Cell c = wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);//method chainning
		DataFormatter df = new DataFormatter();
		String value = df.formatCellValue(c);
		return value;
	}

}
