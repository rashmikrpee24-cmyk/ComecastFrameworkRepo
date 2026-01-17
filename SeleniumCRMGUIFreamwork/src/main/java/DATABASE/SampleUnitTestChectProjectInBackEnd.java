package DATABASE;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.junit.Test;

import com.mysql.cj.jdbc.Driver;

public class SampleUnitTestChectProjectInBackEnd {

	@Test
	public void ProjectCheckTest() throws SQLException{
		String expectedProjectName="FB_1";
		Driver driverRef=new Driver();
		DriverManager.registerDriver(driverRef);
		//step 2:connect to database
		Connection conn=DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm","root@%", "root");
		//step 3:create sql statment
	Statement stat=conn.createStatement();
		//step 4:execute select query and get result
	ResultSet resultset=stat.executeQuery("select* from project");
	resultset.next();
	while(resultset.next())
	{
		String actProjectName=resultset.getString(4);
		if(expectedProjectName.equals(actProjectName)) {
			flag=true;
			System.out.println(expectedProjectName +" is available==PASS");
		}
		if(flag==flase) {
System.out.println(expectedProjectName +" is available==PASS");
    conn.close();

	}
	}

}}
