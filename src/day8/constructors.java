package day8;

public class constructors {
	int a;
	int b;
	constructors(){
		System.out.println("hello world");
	}
	constructors(int a,int b){
		this.a=a;
		this.b=b;
	}
	
	int add() {
		return a+b;
	}
	
	void sub() {
		System.out.println(this.add());
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		constructors c=new constructors();
		constructors e=new constructors(10,20);
		e.sub();

	}

}
