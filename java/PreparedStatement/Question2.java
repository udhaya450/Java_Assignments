package com.java.PreparedStatement;

// 2.Accept student ID and update the mark.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Question2 {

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

            System.out.print("Enter New Mark: ");
            int mark = sc.nextInt();

            String query = "UPDATE student SET mark = ? WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, mark);
            ps.setInt(2, id);

            int result = ps.executeUpdate();

            System.out.println(result + " Record Updated");

            ps.close();
            con.close();
            sc.close();
		}
		catch (SQLException e) {
            e.printStackTrace();
        }

	}

}
