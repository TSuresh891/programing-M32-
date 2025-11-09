package array_Day5;
import helper_class.*;
import java.util.Scanner;

public class InsertArrayInZigZag {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//first array
		int ar[]=ArrayOperations.readArray();
		//second array
		int br[]=ArrayOperations.readArray();
		//third array
		int cr[]=new int[ar.length+br.length];
		
		isMerge(ar,br,cr);
	}
	public static void isMerge(int ar[],int br[],int cr[]) {
		int i=0;
		int j=0;
		int k=0;
		while(k<cr.length) {
			if(i<ar.length) {
				cr[k++]=ar[i++];
			}
			if(j<br.length) {
				cr[k++]=br[j++];
			}
		}
		ArrayOperations.display(cr);
	}

}
