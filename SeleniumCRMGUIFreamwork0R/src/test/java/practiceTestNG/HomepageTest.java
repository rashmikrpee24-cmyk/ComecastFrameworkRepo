package practiceTestNG;
import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomepageTest{
		@Test
		public void homepageTest(Method mtd) {
			System.out.println(mtd.getName() +"Test Start");
			String exptectedPage ="Home Page";
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("http://localhost:8888");
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("admin");
	driver.findElement(By.name("submitButton")).click();
	String actTitle= driver.findElement(By.xpath("//a[contains(text(),'Home')]")).getText();
	Assert.assertEquals(actTitle, exptectedPage);
	driver.close();
	System.out.println(mtd.getName() +"Test END");
	}
		
		@Test
		
		public void verifylogoHomepageTest(Method mtd) {
			System.out.println(mtd.getName() +"Test Start");
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("http://localhost:8888");
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("admin");
	driver.findElement(By.name("submitButton")).click();
	boolean status=driver.findElement(By.xpath("//img[@title='vtiger-crm-logo.gif']")).isEnabled();
	Assert.assertTrue(status);
	driver.close();
	System.out.println(mtd.getName() +"Test END");
	}
	}
		



