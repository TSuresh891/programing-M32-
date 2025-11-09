package day_3;

import helper_class.ArrayOperations;

public class TransferSquareMatrix {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		
		transpose(arr);
		ArrayOperations.display(arr);
	}
	public static void transpose(int[][] arr) {
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr[i].length;j++) {
				int temp=arr[i][j];
				arr[i][j]=arr[j][i];
				arr[j][i]=temp;
			}
		}
	}

}
