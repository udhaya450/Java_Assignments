package com.java.Assignment06_ControlStatements;

import java.util.Scanner;

// Q3. Student Grade System
//
// Accept marks and display grades:
//
// 90–100: A
//
// 75–89: B
//
// 50–74: C
//
// Below 50: Fail
//
// Invalid marks: Display an error message.


public class StudentGradeSystem {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your Mark:");
		double mark=sc.nextDouble();
		
		if(mark>=90&&mark<=100) {
			System.out.println("your Grade is 'A' : Very Good");
		}
		else if(mark>=75&&mark<90) {
			System.out.println("Your Grae is 'B' : Good ");
		}
		else if(mark>=50&&mark<=74) {
			System.out.println("Your Grae is 'C' : Average , Needs Improvement ");
		}
		else if(mark<50) {
			System.out.println("Your Failed");
		}
		
	
		sc.close();

	}

}
