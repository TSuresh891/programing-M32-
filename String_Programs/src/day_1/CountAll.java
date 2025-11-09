package day_1;

import java.util.Scanner;

/**Q)WAJP to find the count of vowels,consonants,
 * digits,special char's**/

public class CountAll {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("enter the String");
		String s=scan.nextLine();
		int vowels=0;
		int consonants=0;
		int digits=0;
		int specialChar=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>='A' && ch<='z') {
				if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'||
						ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
					vowels++;
				else
					consonants++;
			}
			else if(ch>='0' && ch<='9')
				digits++;
			else
				specialChar++;
				
		}
		System.out.println("the count of vowels "+vowels);
		System.out.println("the count of consonants "+consonants);
		System.out.println("the count of digits "+digits);
		System.out.println("the count of special characterstics "+specialChar);
	}
}
