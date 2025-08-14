package day8;
class father{
	void property12() {
		System.out.println("jewels");
	}
}
class son2 extends father{
	void own() {
		System.out.println("from father");
	}
}
class son3 extends father{
	void own() {
		System.out.println("from same father ");
	}
}


public class hierarchal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		son2 s2=new son2();
		son3 s3=new son3();
		s2.property12();
		s3.property12();
		

	}

}
