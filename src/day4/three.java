package day4;

import java.util.Scanner;

public class three {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();int c=0;

		for(int i=1;i<=a;i++) {
			if(a%i==0) {
				c+=1;
			}
		}if(c!=2) {
			System.out.println("Not Prime");
		}else {
			System.out.println("Prime");
		}


	}

}
