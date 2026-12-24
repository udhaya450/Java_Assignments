package com.java.PreparedStatement;

// 4.Accept city and display students from that city.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class Question4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String url="jdbc:mysql://localhost:3306/jdbctask";
		String username="root";
		String password="Root@123";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
            Scanner sc = new Scanner(System.in);
            
            
            System.out.print("Enter City: ");
            String city = sc.nextLine();

            String query = "SELECT * FROM student WHERE city = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, city);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Mark: " + rs.getInt("mark"));
                System.out.println("City: " + rs.getString("city"));

                System.out.println("----------------");
            }

            if (!found) {
                System.out.println("No Students Found");
            }

            rs.close();
            ps.close();
            con.close();
            sc.close();
		}
		catch(SQLException e){
			e.printStackTrace();
		}

	}

}
