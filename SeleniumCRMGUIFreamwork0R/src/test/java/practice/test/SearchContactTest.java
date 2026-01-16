package practice.test;

import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;

import practice.pom.repository.Loginpage;

/**
 * test class for Contact Module
 * @author ranga
 * 
 */

public class SearchContactTest extends BaseClass{
	/**
	 * scenario:login()==>navigate==.createcontact()==verfify
	 */
	@Test
	public void searchcontactTest() {
		/*step1:login to app*/
		Loginpage lp=new Loginpage();
		lp.loginToApp("Username","Password");

}
}