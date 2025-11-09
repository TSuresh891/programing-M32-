package day_1;

/**Q) Print every character with out charAt()**/

public class PrintEachCharString {
    public static void main(String[] args) {
		String s="Suresh";
		char[] ch=s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			System.out.println(ch[i]);
		}
	}
}
