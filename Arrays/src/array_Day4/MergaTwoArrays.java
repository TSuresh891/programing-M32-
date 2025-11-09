package array_Day4;
import helper_class.*;
import java.util.Scanner;

public class MergaTwoArrays {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int ar[]=ArrayOperations.readArray();
		
		int br[]=ArrayOperations.readArray();
		
		int cr[]=new int[ar.length+br.length];
		
		for(int i=0;i<ar.length;i++) {
			cr[i]=ar[i];
		}
		for(int j=0;j<br.length;j++) {
			cr[ar.length+j]=br[j];
		}
		ArrayOperations.display(cr);
		
	}

}
