package com.servlet.connector;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionProvider {
	private static Connection con=null;
	private ConnectionProvider() {}
	
	public static Connection getConnection() {
		
		String url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "shantanu_lab";
		String password = "123";
		
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");	
			con = DriverManager.getConnection(url,username,password);
		} catch (ClassNotFoundException | SQLException e) {
			System.out.println(e.getMessage());
		}
		return con;
	}	
}
