package practice.datadrivertesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class CreateOrgTest {
			public static void main(String[]args) throws IOException {
				FileInputStream fis=new FileInputStream("C:\\Users\\ranga\\Desktop\\commondata01.properties");
				
				Properties pobj=new Properties();
				pobj.load(fis);
		String BROWSER=pobj.getProperty("browser");
		String URL=pobj.getProperty("url");
		String USERNAME=pobj.getProperty("username");
		String PASSWORD=pobj.getProperty("password");
		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(PASSWORD);

}
}
