package practiceTestNG;

import org.testng.annotations.Test;

public class ContactTestNg {
	@Test
	public void createcontacttest() {
		System.out.println("excute createContact with---->HDFC");
	}
	@Test
	public void modifyContacttest() {
		System.out.println("createContact ICICI");
		System.out.println("excute createContect------>HDFC=>ICICI");
	}
	@Test(dependsOnMethods="createcontacttest")
	public void deleteContacttest() {
		System.out.println("create UPI SelectOrg_in_Contact");
		System.out.println("excute createContact-->ICICI");
	}}




