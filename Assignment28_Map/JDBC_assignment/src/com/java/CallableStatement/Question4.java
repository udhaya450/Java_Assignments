package com.java.CallableStatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

//4.Create a stored procedure to display student details using IN parameter.

public class Question4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/jdbctask";
		String username="root";
		String password="Root@123";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			CallableStatement cs = con.prepareCall("{CALL display_details(?)}");
			
			cs.setInt(1, 101);
			ResultSet rs = cs.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getInt("id"));
				System.out.println(rs.getString("name"));
				System.out.println(rs.getInt("marks"));
				System.out.println(rs.getString("city"));
				
			}
		
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}


	}

}
