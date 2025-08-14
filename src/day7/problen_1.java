package day7;

public class problen_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer s=new StringBuffer("Hello World");
		s.reverse();
		String a=s.toString();
		String[] arr=a.split(" ");
		for(String w:arr) {
			System.out.println(w);
		}
			
		}

	}


