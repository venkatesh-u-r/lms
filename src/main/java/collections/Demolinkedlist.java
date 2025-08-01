package collections;

import java.util.LinkedList;

public class Demolinkedlist {

	public static void main(String[] args) {
		LinkedList<String> ll = new LinkedList<String>();
		ll.add("venki");
		ll.add("varu");
		System.out.println(ll.set(0, null));
		System.out.println(ll);

	}

}
