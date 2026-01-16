package practice.datadrivertesting;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class SampleDataDrivenTesting {
	public static void main(String[]args) throws IOException {
		//step01:get the java represenation object of the physical files
		FileInputStream fis=new FileInputStream("C:\\Users\\ranga\\Desktop\\commondata01.properties");
		//step02: properties class,load all the keys
		Properties pobj=new Properties();
		pobj.load(fis);
		//step03:get the based on key
		System.out.println(pobj.getProperty("password"));
	}
	}



