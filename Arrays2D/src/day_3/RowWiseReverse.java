package day_3;

import helper_class.ArrayOperations;

public class RowWiseReverse {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		reverse(arr);
		
	}
	public static void reverse(int[][] arr) {
		for(int i=0;i<arr.length;i++) {
			int k=arr[i].length-1;
			for(int j=0;j<arr.length/2;j++) {
				int temp=arr[i][j];
				arr[i][j]=arr[i][k];
				arr[i][k]=temp;
				k--;
			}
		}
		
		ArrayOperations.display(arr);
		
	}

}
