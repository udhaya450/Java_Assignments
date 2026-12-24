package com.java.PreparedStatement;

// 3.Accept student ID and display student details.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Question3 {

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

            String query = "SELECT * FROM student WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Mark: " + rs.getInt("mark"));
                System.out.println("City: " + rs.getString("city"));

            } else {
                System.out.println("Student Not Found");
            }

            rs.close();
            ps.close();
            con.close();
            sc.close();
		}
		catch (SQLException e) {
            e.printStackTrace();
        }
		

	}

}
