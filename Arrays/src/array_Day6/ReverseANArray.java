package array_Day6;
import helper_class.*;
public class ReverseANArray {
	public static void main(String[] args) {
		int ar[]=ArrayOperations.readArray();
		isReverse(ar);
		
	}
	public static void isReverse(int ar[]) {
		int i=0;
		int j=ar.length-1;
		int temp=0;
		while(i<j) {
			if(i<j)
				temp=ar[i];
			ar[i]=ar[j];
			ar[j]=temp;
			i++;
			j--;
		}
		ArrayOperations.display(ar);
	}

}
