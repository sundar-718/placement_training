package day8;

public class all_in_one {
	
	static int a=10;
	
	static {
		System.out.println("adding the two numbers");
	}
	
	public static int  add(int b) {
		return a+b;
	}
	void display() {
		System.out.println("hello world ");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		all_in_one obj=new all_in_one();
		System.out.println(a);
		System.out.println(all_in_one.add(10));
		all_in_one.a=20;
		System.out.println(all_in_one.add(10));
		obj.display();
	}

}
