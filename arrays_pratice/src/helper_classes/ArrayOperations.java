package helper_classes;
import java.util.Scanner;
public class ArrayOperations {
	public static int[] readArray() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size");
		int size=sc.nextInt();
		int ar[] = new int[size];
		System.out.println("enter the elements in array");
		for(int i=0;i<ar.length;i++) {
			ar[i]=sc.nextInt();
		}
		return ar;
	}

	public static void display(int[] ar) {
		for(int j=0;j<ar.length;j++) {
			System.out.print(ar[j]+" ");
		}

	}
}
