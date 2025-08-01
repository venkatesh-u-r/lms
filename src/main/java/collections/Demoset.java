package collections;

import java.util.HashSet;

public class Demoset {

	public static void main(String[] args) {

		HashSet<String> s = new HashSet<String>();
		s.add("venki");
		s.add("charls");
		s.add("venki");
		s.add(null);
		
		System.out.println(s.getClass());
		
		//System.out.println(s);	
		}

}
