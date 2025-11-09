package numberPatternsDay1.com;

import java.util.Scanner;

public class ProgramPrintAlphabets {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			char a='A';
			for(int j=1;j<=n;j++) {
				if(i>=j)
					System.out.print(a++);
			}
			System.out.println();
		}
	}

}
