package day6;

import java.util.Scanner;

public class snake {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("enter the number of rows : ");
		int row=sc.nextInt();
		System.out.print("enter the number of column : ");
		int col=sc.nextInt();
		int[][] arr=new int[row][col];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print("enter the number for row "+ (i+1)+" column "+ (j+1)+" :");
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<row;i++) {
			if(i%2==0) {
				for(int j=0;j<col;j++) {
					System.out.print(arr[i][j]+" ");
				}
			}
			else {
				for(int k=col-1;k>=0;k--) {
					System.out.print(arr[i][k]+" ");
				}
			}
		}
		sc.close();

	}

}
