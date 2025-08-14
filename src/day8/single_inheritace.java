package day8;

class dad{
	void property() {
		System.out.println("house");
	}
}

class son extends dad{
	void show() {
		System.out.println("bike");
	}
}

public class single_inheritace {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		son obj =new son();
		obj.property();
		obj.show();

	}

}
