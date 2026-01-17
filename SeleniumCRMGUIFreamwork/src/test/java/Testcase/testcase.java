package Testcase;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;



public class testcase {
	public static void main(String[]args) throws Throwable {
		FileInputStream fis=new FileInputStream("C:\\Users\\ranga\\Desktop\\commondata.properties.txt");
		Properties pobj=new Properties();
		pobj.load(fis);
		String BROWSER=pobj.getProperty("browser");
		String URL=pobj.getProperty("url");
		String USERNAME=pobj.getProperty("username");
		String PASSWORD=pobj.getProperty("password");
		//generate random number
		Random random=new Random();
		int randomInt=random.nextInt(1000);
		//read the testscritp date from Excel file
		FileInputStream fis1=new FileInputStream("C:\\Users\\ranga\\Desktop\\CREATECONTACTWITHSUPPORTDATETEST.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		Sheet sh=wb.getSheet("org");
		Row row=sh.getRow(4);
		String orgName=row.getCell(2).toString() + randomInt;
		wb.close();
		WebDriver driver=null;
		if(BROWSER.equals("Chrome")) {
			driver=new ChromeDriver();
		}else if(BROWSER.equals("firefox")) {
		driver=new FirefoxDriver();
	}else if(BROWSER.equals("edge")) {
		driver=new EdgeDriver();
	}else {
		driver=new ChromeDriver();
		}
	
		//login to application
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("URL");
		
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();

		//Navigate to Orgnisation module
		driver.findElement(By.linkText("Contacts")).click();
		
		//click on " create Orgnisation"Button
		driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();
		
		//enter all the deatils&create new 
		driver.findElement(By.xpath("LastName")).sendKeys("lastname");
		driver.findElement(By.name("support_start_date")).clear();
		driver.findElement(By.name("support_start_date")).sendKeys("currentDate");
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		driver.findElement(By.name("support_end_date")).clear();
		driver.findElement(By.name("support_end_date")).sendKeys("DateFor30Days");
		
				//verfiy header orgName info Expected  Result
		String actLastname=driver.findElement(By.id("dtlview_Organization Name")).getText();
		if(actLastname.equals("lastname")) {
			System.out.println("lastname" + "is created==pass");
		}else {
			System.out.println("lastname" + "is created==Fail");
		}
				//logout
				driver.quit();
		}
		}


