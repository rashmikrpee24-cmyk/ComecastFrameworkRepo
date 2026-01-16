package com.comcast.crm.contacttest;
/**
 * @author ranga
 */

import org.testng.Assert;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.cast.crm.ObjectrepositaryUtility.CreatingNewContactPage;
import com.crm.generic.baseutility.Baseclass;

import practice.pom.repository.Homepage;

public class CreatecontactTest extends Baseclass {

	private static final Boolean ture = null;

	@Test(groups="smokTest")
	public void createContactTest() {
 /*READ testScritp data fromExcel*/
		String lastName= elib.getDataFromExcel("contact",1,2)+jlib.getRandomNumber();
		
	                                                                   //step2:navigate to SelectOrg_in_Contact module
		Homepage hp=new Homepage(driver);
		hp.getContactlnk().click();
		                                                            //navigate to Contact module
		
		ConatctPage cp=new ConatctPage(driver);
		hp.getcreateNewOrgBtn().click(); 
		
		                                                   //step3:click on"create contanct"button
		ConatctPage cp=new ConatctPage(driver);
		cp.getCreateContact(lastName);
		                                                                      //step4:enter all the details&create new SelectOrg_in_Contact
		CreatingNewContactPage ccp=new CreatingNewContactPage(driver);
		ccp.createContact(lastName);
		//verfiy header phone number info Expected Result
		String actHeader=cp.getHeaderMsg().getText();
		boolean status=actHeader.contains(lastName);
		Assert.assertEquals(status, ture);
		                                                                       //verify header phone number info ExpectedResult
		String actlastName=driver.findelement(By.id("dtlview_Last Name")).getText();
		
		if(actlastName=driver.equals(lastName)) {
			System.out.println(lastName + "information is verified==PASS");
		}else {
			System.out.println(lastName + "information is verified==FAIL");
		}
		
	}
}
