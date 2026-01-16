package practiceTestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class createOrgTest {
@Test
public void createOrgTest() {
	System.out.println("execute createOrgTest");
	}
	@BeforeSuite
	public void configBS1() {
		System.out.println("execute BS1");
	}
	
	@BeforeClass
	public void configBC2() {
		System.out.println("execute BC2");
	}
	@BeforeMethod
	public void configBM3() {
		System.out.println("execute BM3");
	}
	@Test
	public void createOrgWithindustries() {
		System.out.println("execute createOrgWithindustries");
	}
		@BeforeMethod
		public void configBM4() {
			System.out.println("execute BM4");
		}
		@AfterMethod
		public void configAM5() {
			System.out.println("execute AM5");
		}
		@AfterClass
		public void configAC6() {
			System.out.println("execute AC6");
		
	
}

}
