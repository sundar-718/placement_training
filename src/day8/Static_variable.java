package day8;

public class Static_variable {
	
	int rollno=1;
	String name="sundar ";
	static String collegeName="zion";
	
	public void display(int rollno,String name) {
		System.out.println("rollno : "+rollno+" \tname : "+name+"  \tcollegeName : "+collegeName);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Static_variable a=new Static_variable();
		Static_variable.collegeName="mount zion";
		a.display(a.rollno, a.name);
		a.display(2,"santhosh");
		a.display(3,"shameer ");
		a.display(4,"chellamuthu");
		
		

	}

}
