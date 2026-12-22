package com.java.Assignment06_ControlStatements;

// Q5. Skip Multiples of 3

//Print numbers from 1 to 30, but skip all numbers divisible by 3.

// - Use: for and continue

public class SkipMultiplesof3 {

	public static void main(String[] args) {
		
		for(int i=1;i<=30;i++) {
			
			if(i%3==0) {
				continue;
			}
			System.out.print(i+" ");
			
		}

	}

}
