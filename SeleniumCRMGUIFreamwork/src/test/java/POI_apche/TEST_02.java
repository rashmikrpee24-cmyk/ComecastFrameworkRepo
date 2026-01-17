package POI_apche;


import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class TEST_02 {
	public static void main(String[]args) throws Throwable, IOException  {
 FileInputStream fis=new FileInputStream("‪C:\\Users\\ranga\\Desktop\\bookdata\\bookdata.xlsx\\‪C:\\Users\\ranga\\Desktop\\bookdata\\bookdata.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet("TC_01");
	Row row=sh.getRow(1);
	String column1Data=row.getCell(1).toString();
	System.out.println(column1Data);
	wb.close();
	}
}