package com.java.PreparedStatement;

//5.Accept student ID and delete the record.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Question5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		String url="jdbc:mysql://localhost:3306/jdbctask";
		String username="root";
		String password="Root@123";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
            Scanner sc = new Scanner(System.in);
            
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            String query = "DELETE FROM student WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student Deleted Successfully");
            } else {
                System.out.println("Student Not Found");
            }

            ps.close();
            con.close();
            sc.close();
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
