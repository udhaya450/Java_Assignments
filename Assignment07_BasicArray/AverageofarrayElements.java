package com.java.Assignment07_BasicArray;

// 5.Write a program to calculate the average of all elements in an array

public class AverageofarrayElements {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
			
		}
		double average=sum/arr.length;
		System.out.println("average of array elements :"+average);

	}

}
