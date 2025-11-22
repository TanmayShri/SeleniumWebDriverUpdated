package Day41;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataIntoExcel {
	public static void main(String args[]) throws IOException 
	{
		FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"//Testdata//myfile.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook();
		XSSFSheet sheet=workbook.createSheet("data");
		XSSFRow row1=sheet.createRow(0);
		row1.createCell(0).setCellValue("Java");
		row1.createCell(1).setCellValue("19");
		
		row1.createCell(2).setCellValue("autoamtion");
	workbook.write(file);
	workbook.close();
	file.close();
	
	}
	

}
