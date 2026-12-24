package com.java.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	public static void main(String args[]) {
		
		 String url="jdbc:mysql://localhost:3306/jdbctask";
		 String username="root";
		 String password="Root@123";
		 
		 try {
			 Connection con=DriverManager.getConnection(url,username,password);
			 System.out.println("Database connected successfully");
			 con.close();
		 }
		 catch(SQLException e) {
			 e.printStackTrace();
		 }
	}

	

}
