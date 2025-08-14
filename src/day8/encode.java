package day8;

public class encode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {2,3,7,4,8,3};
		int size=arr.length;
		int[] o=new int[size];
		o[size-1]=arr[size-1];
		for(int i=size-1;i>0;i--) {
			int temp=arr[i-1]-o[i];
			o[i-1]=temp;
			
		}
		for(int var:o) {
			System.out.print(var+" ");
		}
	}

}
