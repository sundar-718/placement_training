package day8;

public class trip {
	String place;
	String location;
	float price;
	String food;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		trip kerala=new trip();
		kerala.place="munnar";
		kerala.location="tea shop";
		kerala.price=10;
		kerala.food="parotta";
		System.out.println(kerala.place);
		System.out.println(kerala.location);
		System.out.println(kerala.price);
		System.out.println(kerala.food);
		System.out.println("----------------------------");
		
		trip america=new trip();
		america.place="new york";
		america.location="Statue of liberty";
		america.price=1000;
		america.food="fried chicken";
		System.out.println(america.place);
		System.out.println(america.location);
		System.out.println(america.price);
		System.out.println(america.food);
		System.out.println("----------------------------");
		
		

	}

}
