package practiceTestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class GetproductTest{
		@Test(dataProvider = "getData")
		public void producttest(String brandName, String productName)throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in");
		
		
		//search product
				driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandName, Keys.ENTER);
		
		//capture product
		String x="//span[text()='iPhone 15 (128 GB) - Black']/../../../../div[3]/div[1]/div[1]/div/div[2]/span[2]/span[2]";
	String price=driver.findElement(By.xpath(x)).getText();
	System.out.println(price);
	driver.quit();
	}
	@DataProvider
	public Object[][]getData(){
		Object[][] objArr=new Object[3][2];
		objArr[0][0]="iPhone";
		objArr[0][1]="iPhone 15 (128 GB) - Black";
		
		objArr[1][0]="iPhone";
		objArr[1][1]="iPhone 15 (128 GB) - Blue";
		
		//objArr[2][0]="iPhone";
		//objArr[2][1]="iPhone 15 (128 GB) - DarkBule";
		return objArr;
}}
