package practiceTestNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class CreateConatact_DP_Test {
	@Test(dataProvider="getData")
	public void createconatactTest(String firstname , String lastname) {
		System.out.println("FristName:"+ firstname +",LastName:"+ lastname);
	}
	@DataProvider
	public Object[][]getData(){
		Object[][] objArr=new Object[2][3];
		objArr[0][0]="Rashmi";
		objArr[0][1]="HR";
		
		objArr[1][1]="same";
		objArr[1][0]="HD";
		
		objArr[2][1]="Json";
		objArr[2][0]="santh";
		return objArr;
	}
}

