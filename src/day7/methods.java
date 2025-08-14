//with args and return type
package day7;

public class methods {
	public static int add(int a,int b) {
		return a+b;
	}
	public int sub(int a,int b) {
		return a-b;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int c=add(10,20);
		System.out.print(c);
		
		
		methods m=new methods();
		int d=m.sub(10,20);
		System.out.println(d);
		
		

	}

}
