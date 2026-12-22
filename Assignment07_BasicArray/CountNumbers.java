package com.java.Assignment07_BasicArray;

// 4.Write a program to count positive numbers, negative numbers and zeros in an array

public class CountNumbers {

	public static void main(String[] args) {
		
		int[] arr= {9,-22,13,-42,0,15,0,-7};
		int count_pos=0;
		int count_neg=0;
		int count_zero=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>0) {
				count_pos++;
			}
			else if(arr[i]<0) {
				count_neg++;
			}
			else {
				count_zero++;
			}
		}
		System.out.println("Positive numbers count :"+count_pos);
		System.out.println("Negative numbers count :"+count_neg);
		System.out.println("zero's count :"+count_zero);


	}

}
