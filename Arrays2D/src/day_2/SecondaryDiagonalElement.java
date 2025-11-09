package day_2;

import helper_class.ArrayOperations;

public class SecondaryDiagonalElement {
	
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
	
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				if(i+j==arr.length-1)
					System.out.println(arr[i][j]);
			}
		}
	}
}
