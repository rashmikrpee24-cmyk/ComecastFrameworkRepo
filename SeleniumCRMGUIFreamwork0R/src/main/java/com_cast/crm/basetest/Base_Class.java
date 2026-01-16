package com_cast.crm.basetest;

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

import com.cast.crm.ObjectrepositaryUtility.HomePage;
import com.cast.crm.ObjectrepositaryUtility.LoginPage;

import com.comcast.crm.generic.database_utility.DataBaseUtility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webDriverutility.JavaUtility;
import com.comcast.crm.generic.webDriverutility.UtilityClassObject;




public class Base_Class {
	 
		// Create Object
		public FileUtility flib = new FileUtility();
		public ExcelUtility elib = new ExcelUtility();
		public JavaUtility jlib = new JavaUtility();
		public DataBaseUtility dlib = new DataBaseUtility();
		public WebDriver driver = null;
		public static WebDriver sdriver = null;

	     @BeforeSuite(groups = { "smokeTest", "regrssionTest" })
		public void configBeforesuit() throws SQLException 
	     {
	    	 System.out.println("===Connect to DB , Report config===");
	 		dlib.getDbconnection();
	 	}

	 	@BeforeClass
	 	public void configBeforeclass() throws Throwable {
	 		System.out.println("===Launch the BROWSER===");
	 		String BROWSER = flib.getDataFromPropertiesFile("browser");
	 		if (BROWSER.equals("chrome")) {
	 			driver = new ChromeDriver();
	 		} else if (BROWSER.equals("firefox")) {
	 			driver = new FirefoxDriver();
	 		} else if (BROWSER.equals("edge")) {
	 			driver = new EdgeDriver();
	     } else {
				driver = new ChromeDriver();
			}
			sdriver = driver;
			HomePage hp = new HomePage(driver);
			UtilityClassObject.setDriver(driver);
		}

		@BeforeMethod(groups = { "smokeTest", "regressionTest" })
		public void configBM() throws Throwable {
			String URL = flib.getDataFromPropertiesFile("url");
			String USERNAME = flib.getDataFromPropertiesFile("username");
			String PASSWORD = flib.getDataFromPropertiesFile("password");
			LoginPage lp = new LoginPage(driver);
			lp.loginToapp(URL, USERNAME, PASSWORD);
		}
		@AfterMethod(groups = { "smokeTest", "regrssionTest" })
		public void configAM() {
			System.out.println("=logout=");
			HomePage hp = new HomePage(driver);
			hp.logOut();
		}

		@AfterClass
		public void configAC() {
			System.out.println("==Close the BROWSER==");
			driver.quit();
		}
	    @AfterSuite
	     public void configAS()throws SQLException {
	    	System.out.println("==close Db, Report backup==");
			dlib.getDbClose(); 
		}

	
		}


