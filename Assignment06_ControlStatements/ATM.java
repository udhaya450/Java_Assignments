package com.java.Assignment06_ControlStatements;

import java.util.Scanner;

//   Q1.ATM Withdrawal

// - An ATM allows withdrawal only if the PIN is correct and the account balance is sufficient. Otherwise, display the appropriate error message.

// -  Use: if-else

// - Test cases: Correct PIN and sufficient balance; incorrect PIN; insufficient balance.

public class ATM {
	
	public static void main(String[] args) {
		int CorrectPIN=1234;
		double balance=10000;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your PIN :");
		int PIN=sc.nextInt();
		
		if(PIN !=CorrectPIN) 
		{
			System.out.println("InCorrect PIN");
		}
		else {
			System.out.println("Enter Your Withdrwal Amount :");
			double amount=sc.nextDouble();
			
			if(balance<amount){
				System.out.println("Insufficent Balance");
			}
			else {
               balance=balance-amount;
               System.out.println("Successfull Withdrwal");
               System.out.println("Remaining Balance :"+balance);
			}
		}
		sc.close();

	}

}




//Q4. Login Attempt System
//
//A user has three login attempts. If the password is correct, display “Login Successful” and stop the loop. Otherwise, display “Invalid Password.”

//- Use: while and break



//Q5. Skip Multiples of 3

//Print numbers from 1 to 30, but skip all numbers divisible by 3.

//- Use: for and continue
