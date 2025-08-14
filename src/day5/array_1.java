package day5;

import java.util.Scanner;

public class array_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int m=0;
		int[] arr=new int[size];
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++) {
			m=arr[i];
			for(int j=1;j<arr.length;j++) {
				if(m<arr[j]) {
					m=arr[j];
				}
			}
		}
		System.out.println("the max number :"+m);

	}

}
