package com.crm.generic.baseutility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Baseclass {
	@Test
	public void createOrgTest() {
		System.out.println("==Connect to DB,Report Config==");
		}
		@BeforeSuite
		public void configBS1() {
			System.out.println("==Connect to DB,Report Config==");
		}
		
		@BeforeClass
		public void configBC2() {
			System.out.println("==Launch the BROWSER==");
		}
		@BeforeMethod
		public void configBM3() {
			System.out.println("==login==");
		}
			@AfterMethod
			public void configAM5() {
				System.out.println("==logout==");
			}
			@AfterClass
			public void configAC6() {
				System.out.println("==Close the BROWSER==");
			}
			@AfterSuite
			public void configAS() {
				System.out.println("==close Db,Report backup==");
			}
		
	}

	


