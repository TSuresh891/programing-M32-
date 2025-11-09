package day_3;

import helper_class.ArrayOperations;

public class ColumnWiseReverse {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		
		reverse(arr);
	}
	public static void reverse(int[][] arr) {
		int k=arr.length-1;
		for(int i=0;i<arr.length/2;i++) {
			for(int j=0;j<arr.length;j++) {
				int temp=arr[i][j];
				 arr[i][j]=arr[k][j];
				 arr[k][j]=temp; 
			}
			k--;
			
		}
		
		ArrayOperations.display(arr);
	}

}
