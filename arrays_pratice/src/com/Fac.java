package com;

public class Fac {
	public static void main(String[] args) {
		int[] arr=ArrayOperations.readArray();
		for(int i=0;i<arr.length;i++) {
			int fac=isFactorial(arr[i]);
			System.out.println("factorial of "+arr[i]+ "---->" +fac);
		}
	}

	private static int isFactorial(int num) {
		int fac=1;
		for(int i=1;i<=num;i++) {
			fac=fac*i;
		}
		return fac;
	}

}
