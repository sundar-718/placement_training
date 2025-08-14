package day2;

import java.util.Scanner;

public class eight {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner san = new Scanner(System.in);
		System.out.print("Enter a Postive Number: ");
		int num = san.nextInt();
		String ans = (num%2 == 0)?"The Number "+num+" is Even":"The Number " +num+" is Odd";
		System.out.println(ans);

	}

}
