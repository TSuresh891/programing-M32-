package array_Day5;
import helper_class.*;
import java.util.Scanner;

public class RemoveElementAtIndexInSameArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int ar[]=ArrayOperations.readArray();
		
		System.out.println("Enter the index");
		int index=sc.nextInt();
		
		isRemove(ar,index);
		
	}
	public static void isRemove(int ar[],int index) {
		int j=index;
		while(j<ar.length-1) {
			ar[j]=ar[j+1];
			j++;
		}
		ar[j]=0;
		ArrayOperations.display(ar);
	}

}
