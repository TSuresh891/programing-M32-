package com;

public class SecondLargest {
	public static void main(String[] args) {
		int arr[] = ArrayOperations.readArray();
		int flarge=arr[0];
		int slarge=Integer.MIN_VALUE;
		System.out.println(Integer.MAX_VALUE);
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>flarge)
			{
				slarge=flarge;
				flarge=arr[i];
			}
			else if(arr[i]>slarge && arr[i]!=flarge)
			{
				slarge=arr[i];
			}
		}
		System.out.println("The second largest element in array is: "+slarge);
	}
}
