package POI_apche;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class test_03 {
	public static void main(String[]args) {
		FileInputStream fis=new FileInputStream(null);	
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("args");
	}

}
