package parabank.parasoft.com.UTILITIES;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	public String getDataFromExcel(String sheetName , int rowNum , int celNum) throws EncryptedDocumentException, IOException{
		
	FileInputStream fis= new FileInputStream ("./src/test/resources/parabankData.xlsx/parabankData.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet(sheetName);
	String data = sh.getRow(rowNum).getCell(celNum).getStringCellValue();
	wb.close();
	return data;
	
	
	}
	
	public int getRowcount(String sheetName) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis= new FileInputStream ("./src/test/resources/parabankData.xlsx/parabankData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetName);
		int rowCount = sh.getLastRowNum();
		return rowCount;
	}
	
	public void setDataIntoExcel(String sheetName , int rowNum , int celNum , String data) throws EncryptedDocumentException, IOException {
	
	FileInputStream fis= new FileInputStream ("./src/test/resources/parabankData.xlsx/parabankData.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet(sheetName);
	sh.getRow(rowNum).createCell(celNum).setCellValue(data);
	FileOutputStream fos = new FileOutputStream (".com/src/test/resources/parabankData.xlsx/parabankData.xlsx");
	wb.write(fos);
	wb.close();
	
	}
	
	public short getLastCellNum(String sheet , int row) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream ("./src/test/resources/parabankData.xlsx/parabankData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		short data = wb.getSheet(sheet).getRow(row).getLastCellNum();
		wb.close();
		return data;
	}
	
}
