package day8;

import java.util.Scanner;

public class string_reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			char t=s.charAt(i);
			rev+=t;
		}
		System.out.println(rev);
	}

}
