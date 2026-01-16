package com.comcast.crm.basetest;

import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.cast.crm.ObjectrepositaryUtility.HomePage;
import com.comcast.crm.generic.database_utility.DataBaseUtility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.fileutility.JSONUtility;

import practice.pom.repository.Homepage;
import practice.pom.repository.Loginpage;
import practiceTestNG.HomepageTest;

public class BaseClass {
	  /* create object */
	public DataBaseUtility dbLib=new DataBaseUtility();
	public FileUtility fLib=new FileUtility();
	public    ExcelUtility eLib=new ExcelUtility();
	public	JSONUtility jLib = new JSONUtility();
	public   WebDriver driver=null;
	@BeforeSuite(groups= {"smokeTest", "regressionTest"})
	public void configBS() throws SQLException {
		System.out.println("=====connect to DB,Report Config=====");
		dbLib.getDbconnection();
	}
	
	@Parameters("BROWSER")
	@BeforeClass(groups= {"smokeTest", "regressionTest"})
	public void configBC(String browser) throws Throwable {
		System.out.println("=====Launch a browser===== ");
		String BROWSER=browser;
				//fLib.getDataFromPropertiesFile("browser");
		
	         if(BROWSER.equals("chrome")) {
	        	 driver=new ChromeDriver();
	         }
	         else if(BROWSER.equals("firefox")) {
	        	 driver=new FirefoxDriver();
	         }else if(BROWSER.equals("edge")) {
	        	 driver=new EdgeDriver();
	         }else {
	        	 driver=new ChromeDriver();
	         }
	}
	 @BeforeMethod(groups= {"smokeTest", "regressionTest"})
	    public void configBM() throws Throwable {
	    	System.out.println("==login== ");
	    	String URL=fLib.getDataFromPropertiesFile("url");
	    	String USERNAME=fLib.getDataFromPropertiesFile("username");
	    	String PASSWORD=fLib.getDataFromPropertiesFile("password");
	    	Loginpage lp=new Loginpage();
	    	lp.loginToapp(URL, USERNAME, PASSWORD);
	    }
	 
	 @AfterMethod(groups= {"smokeTest", "regressionTest"})
		public void configAfterMethod() {
			System.out.println("==logout==");
			Homepage hp=new Homepage();
			hp.logOut();
			
		}
	@AfterClass(groups= {"smokeTest", "regressionTest"})
	public void configAfterClass() throws SQLException {
		System.out.println("=====close browser=====");
		driver.quit();
	}
	@AfterSuite(groups= {"smokeTest", "regressionTest"})
	public void configAS() throws SQLException {
		System.out.println("====close DB,Report Backup====");
		dbLib.closeDbconnection();
	}
	//@BeforeTest//iftodopreconditionbefordoingparallelexecution
	

}