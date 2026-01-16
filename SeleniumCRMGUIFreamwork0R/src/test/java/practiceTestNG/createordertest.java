package practiceTestNG;

import org.testng.annotations.Test;

public class createordertest {
	@Test(invocationCount=10)
	public void createorderTest() {
		for(int i=0; i<10; i++);
		System.out.println("Execute createorderTest--->123");
		
}
	@Test(enabled=false)
	public void billingorderTest() {
		System.out.println("Execute billingorderTest--->123");
	}
	
}

