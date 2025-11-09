package day_1;

import helper_class.ArrayOperations;

public class SumOfDigits {
	public static void main(String[] args) {
		int sum=0;
		
		int[][] arr=ArrayOperations.readArray();
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				sum=sum+arr[i][j];
			}
		}
		
		System.out.println("Sum of martix "+sum);
	}

}
