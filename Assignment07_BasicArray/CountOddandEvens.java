package com.java.Assignment07_BasicArray;

// 3.Write a program to count how many even and odd numbers are present in an array.
public class CountOddandEvens {

	public static void main(String[] args) {
		
		int[] arr= {11,22,33,44,55};
		int count_odd=0;
		int count_even=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				count_even++;
			}
			else {
				count_odd++;
			}
		}
		System.out.println("Odd numbers count :"+count_odd);
		System.out.println("Even numbers count :"+count_even);
		
		
		

	}

}
