package day4;

import java.util.Scanner;

public class ten {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int c=0;
		while(a!=0) {
			a=a/10;
			c+=1;
		}
		System.out.println(c);


	}

}
