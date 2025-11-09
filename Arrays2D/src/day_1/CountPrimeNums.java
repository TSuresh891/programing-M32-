package day_1;

import helper_class.ArrayOperations;

public class CountPrimeNums {
	public static void main(String[] args) {
		int count=0;
		int[][] arr=ArrayOperations.readArray();
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				if(arr[i][j]%j==0) {
					count++;
				}
			}
		}
		System.out.println(count);
	}

}
