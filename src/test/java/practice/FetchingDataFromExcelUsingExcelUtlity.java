package practice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import genericUtility.ExcelUtility;

public class FetchingDataFromExcelUsingExcelUtlity {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		ExcelUtility eUtil = new ExcelUtility();
	    String value = eUtil.getSingleCellDataFromExcel("Cars", 2, 3);
		System.out.println(value);
		

	}

}
