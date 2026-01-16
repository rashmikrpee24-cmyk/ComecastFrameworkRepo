package practice.datadrivertesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ReadTheTestdata {
	public static void main(String[]args) throws Throwable, IOException {
		//step01:get the excel path location &java object of the physical ExcelFile
		FileInputStream fis=new FileInputStream("‪C:\\Users\\ranga\\Desktop\\Book1Facebook.xlsx1.xlsx");
		//step02:open the workbook in read Mode
		Workbook wb=WorkbookFactory.create(fis);
		//step03:get the control of the"org" Sheet
		Sheet sh=wb.getSheet("org");
		//step04:get the control of the"1st"Row"
		Row row=sh.getRow(4);
		//step05:get the control of the"2st"cell &read the String data
		Cell cel=row.getCell(1);
		String data=cel.getStringCellValue();
		System.out.println(data);
		//step06:close the workbook
		wb.close();
	}

}
