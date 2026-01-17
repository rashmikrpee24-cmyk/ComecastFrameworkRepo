package POI_apche;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class test_01 {
	public static void main(String[]args) throws Throwable, IOException {
		//step-01:Get the Excel path location and java object of the physical file
		FileInputStream fis=new FileInputStream("‪‪‪");
		//step-02:open the workbook in read mode
		Workbook wb=WorkbookFactory.create(fis);
		//step-03:Get thecomtrol of the"arg"sheet
	Sheet sh=wb.getSheet("args");
		//step-04:Get the control of thr"1st"row
	Row row=sh.getRow(1);
		//step-05:Get the control of the "2nd"cell and read the string data
	Cell cell=row.getCell(2);
	String data=cell.getStringCellValue();
	System.out.println(data);
		//step-06:close the workbook
	wb.close();
	}

}
