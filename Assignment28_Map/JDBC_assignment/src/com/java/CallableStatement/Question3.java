package com.java.CallableStatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// 3.Create a stored procedure to delete a student.

public class Question3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/jdbctask";
		String username="root";
		String password="Root@123";
		

		try {
			Connection con = DriverManager.getConnection(url,username,password);
			CallableStatement cs = con.prepareCall("{CALL delete_student(?)}");
			
			cs.setInt(1, 201);
			cs.execute();
			System.out.println("deleted sucessfully");
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
