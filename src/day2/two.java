package day2;

import java.util.Scanner;

public class two {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner san =  new Scanner(System.in);
		System.out.print("Please enter number 1: ");
		int num1 = san.nextInt();
		System.out.print("Please enter number 2: ");
		int num2 = san.nextInt();
		
	   System.out.println(num1 > num2);
	   System.out.println(num1 < num2);
	   System.out.println(num1 >= num2);
	   System.out.println(num1 <= num2);
	   System.out.println(num1 == num2);
	   System.out.println(num1 != num2);


	}

}
