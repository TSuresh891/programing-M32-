package day_3;

import helper_class.ArrayOperations;

public class RotateClockWise {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		
		TransferSquareMatrix.transpose(arr);
		
		RowWiseReverse.reverse(arr);
		
		ArrayOperations.display(arr);
	}
	

}
