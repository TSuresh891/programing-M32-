package day_2;

import helper_class.ArrayOperations;

public class RowWIseLargestElement {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		
		
		for(int i=0;i<arr.length;i++) {
			int larg=0;
			for(int j=0;j<arr[i].length;j++) {
				if(arr[i][j]>larg)
					larg=arr[i][j];
				else
					larg=larg;
			}
			System.out.println(i+" largest element in row "+larg);
		}
	}

}
