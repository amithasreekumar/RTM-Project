package Utilities;

import java.io.FileInputStream;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import ConstantsData.ConstantsData;
public class FetchDataFromExcel {
	
	public static String getDataFromExcel(int x, int y) throws EncryptedDocumentException, IOException {   //if i want to call data from excel file i will use this utility
		FileInputStream fs= new FileInputStream(ConstantsData.Excel_path);
		Workbook wb = WorkbookFactory.create(fs);
		Sheet s1= wb.getSheetAt(0);
		Row r1=s1.getRow(x);
		Cell c1= r1.getCell(y);
		String url= c1.getStringCellValue();
		 return url;
		
	}

}
