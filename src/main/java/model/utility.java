package model;

import java.sql.Connection;
import java.sql.DriverManager;

import org.springframework.context.annotation.Configuration;

@Configuration
public class utility {
	public Connection getConnection() throws Exception
	{
		String url = "jdbc:mysql://localhost:3306/Student?useSSL=false";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con= DriverManager.getConnection(url,"root","root");
		return con;
	}

}
