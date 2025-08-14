package day8;

class grandpa{
	void property1(){
		System.out.println("old house");
	}
}
class dad1 extends grandpa{
	void property() {
		System.out.println("house");
	}
}
class son1 extends dad1{
	void show() {
		System.out.println("bike");
	}
}

public class multi_level {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		son1 s=new son1();
		s.property1();
		s.property();
		s.show();

	}

}
