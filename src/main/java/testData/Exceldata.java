package testData;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Exceldata {

	static String excelpathinfo="C:\\Users\\kiran\\eclipse-workspace\\Ecom9amproject\\resources\\testdata\\testdatanew.xlsx";
	
	
	public String readdata(int row , int cell) throws IOException {
		
		FileInputStream fis = new FileInputStream(excelpathinfo);
		
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		return wb.getSheet("Sheet2").getRow(row).getCell(cell).getStringCellValue();
		
	}
	

	
	
	public void writedata(int row , int cell , String value) throws IOException {
		
FileInputStream fis = new FileInputStream(excelpathinfo);
		
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		
		wb.getSheet("Sheet2").getRow(row).createCell(cell).setCellValue(value);
		
		FileOutputStream fos = new FileOutputStream(excelpathinfo);
		wb.write(fos);
		fos.close();
		
	}
	
	
	
}
