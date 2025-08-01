package collections;

import java.util.HashMap;

public class Demohashmap {

	public static void main(String[] args) {
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		hm.put(1,"veni");
		hm.put(10, "pandu");
		hm.put(14, "DL");
		hm.put(10, "vid");
		hm.put(5, "pandu");
		hm.put(7, "samj");
		System.err.println(hm.put(7, "pandu"));
		System.out.println(hm);

	}

}
