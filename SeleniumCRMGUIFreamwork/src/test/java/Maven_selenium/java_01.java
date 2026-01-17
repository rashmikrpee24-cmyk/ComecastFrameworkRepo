package Maven_selenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class java_01 {
@Test
public static void main(String[]args) throws IOException {
	FileInputStream fis=new FileInputStream("C:\\Users\\ranga\\Desktop\\Commondata.prapertices files.txt");
	Properties pobj=new Properties();
	pobj.load(fis);
	String BROWSER=pobj.getProperty("browser");
	String URL=pobj.getProperty("URL");
	String USERNAME=pobj.getProperty("user_name");
	String PASSWORD=pobj.getProperty("password");
	WebDriver driver=new FirefoxDriver();
	driver.get("http://49.249.28.218:8888/");
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("manger");
	driver.findElement(By.id("submitButton")).click();
	driver.findElement(By.linkText("organizations")).click();
	System.out.println(BROWSER);
	System.out.println(URL);
	System.out.println(USERNAME);
	System.out.println(PASSWORD);
	driver.quit();
}
}
