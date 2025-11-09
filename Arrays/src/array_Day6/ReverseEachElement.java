package array_Day6;
import helper_class.*;
public class ReverseEachElement {
	public static void main(String[] args) {
		int ar[]=ArrayOperations.readArray();
		isReverse(ar);
	}
	public static void isReverse(int ar[]) {
		for(int i=0;i<ar.length;i++) {
			int rev=0;
			for(int j=0;j<ar[i];j++) {
			int digit =ar[i]%10;
			rev=rev*10+digit;
			ar[i]=ar[i]/10;
			}
			ar[i]=rev;
		}
		ArrayOperations.display(ar);
		
	}

}
