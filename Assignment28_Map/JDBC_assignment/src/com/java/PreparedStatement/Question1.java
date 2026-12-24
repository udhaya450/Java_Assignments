package com.java.PreparedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;



// 1. Accept student ID, name, mark and city using Scanner and insert the record.

public class Question1 {

	public static void main(String[] args) {
		
		String url="jdbc:mysql://localhost:3306/jdbctask";
		String username="root";
		String password="Root@123";
		
		//Accept student ID, name, mark and city using Scanner and insert the record.
		
		try {
            Connection con = DriverManager.getConnection(url,username,password);

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Student Mark: ");
            int mark = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student City: ");
            String city = sc.nextLine();

            String query = "INSERT INTO student VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, mark);
            ps.setString(4, city);

            int result = ps.executeUpdate();

            System.out.println(result + " Student Inserted Successfully");

            ps.close();
            con.close();
            sc.close();

        } 
		catch (SQLException e) {
            e.printStackTrace();
        }
	}

}
