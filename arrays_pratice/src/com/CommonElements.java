package com;

public class CommonElements {
	public static void main(String[] args) {
		int arr[]=ArrayOperations.readArray();
		int brr[]=ArrayOperations.readArray();
		for(int i=0;i<arr.length;i++)
		{
			int count=1;
			for(int j=0;j<brr.length;j++)
			{
				if(arr[i]==brr[j])
				{
					count++;
					brr[j]=Integer.MIN_VALUE;
				}
			}
			if(count>1 && arr[i]!=Integer.MIN_VALUE)
				System.out.println("Common elements in both the array is "+arr[i]);
		}
	}

}
