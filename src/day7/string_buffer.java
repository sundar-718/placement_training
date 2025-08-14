package day7;

public class string_buffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer s=new StringBuffer("hello");
		System.out.println(s);
		s.append(",world");
		System.out.println(s);
		s.insert(5,"java");
		System.out.println(s);
		s.delete(3,5);
		System.out.println(s);
		s.reverse();
		System.out.println(s);
		s.replace(0, 4, "a");
		System.out.println(s);

	}

}
