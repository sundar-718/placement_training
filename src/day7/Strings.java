package day7;

public class Strings {

	public static void main(java.lang.String[] args) {
		// TODO Auto-generated method stub
		String s="Hello";
		String s12=" hello ";
		String s1=new String("Hello");
		System.out.println(s==s1);
		System.out.println(s==s12);
        System.out.println(s.equals(s12));
		System.out.println(s.equalsIgnoreCase(s12));
        System.out.println(s.length());
        System.out.println(s.trim());
        System.out.println(s.trim().length());
        String se="Hello /World";
        System.out.println(se.trim().length());
        String[] d=se.split(" /");
        for(String v:d) {
        		System.out.println(v);
        }
        System.out.println(se.substring(3));
        System.out.println(se.contains("da"));
        System.out.println(se.startsWith("wor"));
        System.out.println(se.endsWith("ld"));
        System.out.println(se.charAt(3));
        System.out.println(se.indexOf('o'));
        System.out.println(se.lastIndexOf('o'));
        System.out.println(s.concat(" world"));
        System.out.println(se.toUpperCase());
        System.out.println(se.toLowerCase());
        System.out.println(se.replace('o','a'));
     
        
	}

}
