package Maven_selenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class test_01 {

	public static void main(String[]args) throws IOException  {
		//step-01:get the java representation object of the physical file
		FileInputStream fis=new FileInputStream("C:\\Users\\ranga\\Desktop\\Commondata.prapertices files.txt");
	//step-02:using properties class,load all the keys
		Properties pobj=new Properties();
		pobj.load(fis);
		//step-03:get the value based on key
		System.out.println(pobj.getProperty("browser"));
	}	
}