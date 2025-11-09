package numberPatternsDay2.com;

import java.util.Scanner;

public class Program0_1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			int a=n;
			for(int j=1;j<=n;j++) {
				if(i+j>=n+1)
					System.out.print(a--%2);
				else
					System.out.print(" ");
			}
			System.out.println();
		}
	}
}
