package practiceTestNG;

import org.testng.annotations.Test;

public class OrderTest {
	@Test
	public void createorderTest() {
		System.out.println("Execute createorderTest--->123");
		String str=null;
		System.out.println(str.equals("123"));
}
	@Test(dependsOnMethods="createorderTest")
	public void billingorderTest() {
		System.out.println("Execute billingorderTest--->123");
	}
	
}
	