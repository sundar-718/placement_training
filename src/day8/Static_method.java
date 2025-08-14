package day8;

public class Static_method {
	
	int a=10;
	static int b=20;
	
	public static int add(int a ) {
		Static_method.b=10;
		return a+b;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(Static_method.add(10));
		

	}

}
