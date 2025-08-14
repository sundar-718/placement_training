package day4;

import java.util.Scanner;

public class two {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=a>b?a:b;
		int gcd=0;
		for(int i=1;i<=c;i++) {
			if((a%i==0 && b%i==0)&&i>gcd) {
				gcd=i;
			}
		}
		System.out.println("GCD "+gcd);


	}

}
