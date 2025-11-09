package day_2;

import helper_class.ArrayOperations;

public class AdditionOfTwoMartix {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		
		int[][] brr=ArrayOperations.readArray();
		
		if(arr.length==brr.length && arr[0].length==brr[0].length) {
			int[][] crr=new int[arr.length][arr[0].length];
			
			for(int i=0;i<arr.length;i++) {
				for(int j=0;j<arr[i].length;j++) {
					crr[i][j]=arr[i][j]+brr[i][j];
				}
			}
			ArrayOperations.display(crr);
		}
		else
			System.out.println("Matrix sizs are not same");
	}

}
