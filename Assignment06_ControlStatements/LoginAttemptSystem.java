 
package com.java.Assignment06_ControlStatements;

import java.util.Scanner;

// Q4. Login Attempt System

// A user has three login attempts. If the password is correct, display “Login Successful” and stop the loop. Otherwise, display “Invalid Password.”

// - Use: while and break



public class LoginAttemptSystem {

	public static void main(String[] args) {
		
		String correctpassword="java@123";
		int attempt=1;
		Scanner sc=new Scanner(System.in);
		
		while(attempt<=3) {
			System.out.println("Enter Your password");
			String password=sc.nextLine();
			if(password.equals(correctpassword)) {
				System.out.println("Login Succssfull");
				break;
			}
			else {
				System.out.println("Invalid Password");
			}
			attempt++;
		}
		
		if(attempt>3) {
			System.out.println("Maximum attempts Reached");
		}
		
		sc.close();
		

	}

}
