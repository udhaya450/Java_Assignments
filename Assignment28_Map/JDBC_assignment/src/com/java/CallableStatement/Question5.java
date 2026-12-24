package com.java.CallableStatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;

//5.Create a stored procedure to return student marks using OUT parameter.


public class Question5 {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbctask";
		String username="root";
		String password="Root@123";
		
		 try {
	          Connection con = DriverManager.getConnection(url, username, password);
	          CallableStatement cs =con.prepareCall("{CALL get_marks(?,?)}");

	          cs.setInt(1, 1);

	          cs.registerOutParameter(2, Types.INTEGER);

	          cs.execute();

	          int marks = cs.getInt(2);

	          System.out.println("Student Marks: " + marks);

	          cs.close();
	          con.close();

	        } 
		 catch(SQLException e) {
	          e.printStackTrace();
	        }

	}

}
