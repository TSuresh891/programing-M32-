package array_Day8;
import helper_class.*;
public class FrequencyOfNums {
	public static void main(String[] args) {
		int ar[]=ArrayOperations.readArray();
		
		for(int i=0;i<ar.length;i++) {
			int count=1;
			for(int j=i+1;j<ar.length;j++) {
				if(ar[i]==ar[j]&& ar[i]!=0) {
					count++;
					ar[j]=0;
					
				}
			}
	
			if(count>1)
				System.out.println(ar[i]+" "+count);
		}
	}

}
