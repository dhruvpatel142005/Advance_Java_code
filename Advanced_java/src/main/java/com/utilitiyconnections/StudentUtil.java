package com.utilitiyconnections;
import java.sql.Connection;
import java.sql.DriverManager;

public class StudentUtil {
	public static Connection getconnection() {
		Connection conn=null;
		try {	 
			Class.forName("com.mysql.jdbc.Driver");
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/java_first","root","");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return conn;
	}
}
 