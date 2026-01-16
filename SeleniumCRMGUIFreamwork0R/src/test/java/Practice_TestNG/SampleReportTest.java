package Practice_TestNG;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleReportTest {
	public ExtentReports report;
	@BeforeSuite
	public void configBS() {
		//Spaet report config
				ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report.html");
				spark.config().setDocumentTitle("CRM Test Suit Results");
				spark.config().setReportName("CMR Report");
				spark.config().setTheme(Theme.DARK);
				
				//Add env information & create test
			 report=new ExtentReports();
				report.attachReporter(spark);
				report.setSystemInfo("OS","Window-10");
				report.setSystemInfo("BROWSER","CHROME-100");
	}
	@AfterSuite
	public void configAS() {
		report.flush();

	}
	@Test
public void Createcontact() {
		//Spaet report config
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report.html");
		spark.config().setDocumentTitle("CRM Test Suit Results");
		spark.config().setReportName("CMR Report");
		spark.config().setTheme(Theme.DARK);
		//Add env information & create test
		ExtentReports report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS","Window-10");
		report.setSystemInfo("BROWSER","CHROME-100");
		ExtentTest test=report.createTest("createContactTest");
		test.log(Status.INFO, "login to app");//System.out.println("login to app");
		test.log(Status.INFO, "Navigate to contact page");//System.out.println("Navigate to contact page");
		test.log(Status.INFO, "Create contact");//System.out.println("Create contact");
		if("HDFC".equals("HDFC")) {
			test.log(Status.PASS,"contact is create");
		}else {
			test.log(Status.FAIL,"contact is not create");

	}
		report.flush();
		
}
	@Test
	public void CreatecontactWithORG()
	{
			
			ExtentTest test=report.createTest("CreatecontactWithORG");
			test.log(Status.INFO, "login to app");//System.out.println("login to app");
			test.log(Status.INFO, "Navigate to contact page");//System.out.println("Navigate to contact page");
			test.log(Status.INFO, "Create contact");//System.out.println("Create contact");
			if("HDFC".equals("HDFC")) {
				test.log(Status.PASS,"contact is create");
			}else {
				test.log(Status.FAIL,"contact is not create");

		}
			report.flush();	
			
	}



@Test
public void CreatecontactWithphonenumber()
{
		
		ExtentTest test=report.createTest("createContctWithPhoneNumber");
		test.log(Status.INFO, "login to app");//System.out.println("login to app");
		test.log(Status.INFO, "Navigate to contact page");//System.out.println("Navigate to contact page");
		test.log(Status.INFO, "Create contact");//System.out.println("Create contact");
		if("HDFC".equals("HDFC")) {
			test.log(Status.PASS,"contact is create");
		}else {
			test.log(Status.FAIL,"contact is not create");

	}
		report.flush();	
		
}

}
