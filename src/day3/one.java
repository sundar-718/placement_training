package day3;

import java.util.Scanner;

public class one {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
		if((n%3==0)&&(n%5==0)) {
			System.out.println("fizzbizz");
		
		}
		else if(n%3==0) {
			System.out.println("fizz");
		}
		else if(n%5==0){
			System.out.println("bizz");
		}
		else {
			System.out.println("NO fizz bizz");
		}


	}

}
