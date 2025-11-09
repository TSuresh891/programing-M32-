package array_Day1;

import java.util.Scanner;

public class CharacterInFirstName {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size");
		int size=sc.nextInt();
		
		String[] st=new String[size];
		
		for(int i=0;i<st.length;i++) {
			st[i]=sc.next();
		}
		for(int j=0;j<st.length;j++) {
			System.out.println(st[j].charAt(0));
		}
		
	}

}
