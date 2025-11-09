package com;

public class AverageElement {
	public static void main(String[] args) {
	   int[] arr=ArrayOperations.readArray();
		int sum=0;
		int total=arr.length;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		double avg=(double) sum/total;
		System.out.println("average of nums "+avg);
	}

}
