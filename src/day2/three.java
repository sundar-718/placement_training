package day2;

import java.util.Scanner;

public class three {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner san = new Scanner(System.in);
		// TODO Auto-generated method stub
		System.out.print("Enter the number 1: ");
		int num1 = san.nextInt();
		System.out.print("Enter the  number 2: ");
		int num2 = san.nextInt();
		System.out.println(num1==1 && num2==0);
		System.out.println(num1==10 || num2==5);
		System.out.println(!(num1==10) || !(num2==5));

	}

}
