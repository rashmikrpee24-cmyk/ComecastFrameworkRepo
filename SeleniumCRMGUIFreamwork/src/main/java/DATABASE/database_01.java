package DATABASE;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class database_01 {
	public static void main(String[]args) throws Throwable {
		//step 1:load/register the database driver
		Driver driverRef=new Driver();
		DriverManager.registerDriver(driverRef);
		//step 2:connect to database
		Connection conn=DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm","root@%", "root");
		//step 3:create sql statment
	Statement stat=conn.createStatement();
		//step 4:execute select query and get result
	ResultSet resultset=stat.executeQuery("select* from project");
	resultset.next();
		//step 5:close the connection
	
	while(resultset.next())
	{
System.out.println(resultset.getString(1));
	}
    conn.close();
}}
