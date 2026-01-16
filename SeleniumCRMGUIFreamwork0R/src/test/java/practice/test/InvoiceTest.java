package practice.test;

import org.testng.annotations.Test;

import com.crm.generic.baseutility.Baseclass;

public class InvoiceTest extends Baseclass{
	@Test
	public void createInvoiceTest() {
		System.out.println("execut createInvoiceTest");
	}
	@Test
	public void createInvoiceWithContact() {
		System.out.println("execut createInvoiceWithContactTest");
	}
}
