package string_day4;

import java.util.Arrays;
import java.util.Scanner;

public class StringConvertIntoCharcterArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String");
		String s1=sc.nextLine();
		char[] ar=new char[s1.length()];
		
		//to char array
		for(int i=0;i<s1.length();i++) {
			ar[i]=s1.charAt(i);
		}
		System.out.println(Arrays.toString(ar));

	}

}
