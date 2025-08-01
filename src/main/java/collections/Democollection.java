package collections;

import java.util.ArrayList;

public class Democollection {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<Integer>();
		num.add(100);
		num.add(20);
		num.add(420);
		num.add(14);
		num.addFirst(12);
		num.add(2, 456);
		num.remove(1);
		//num.remo
		System.out.println(num);
		System.out.println(num.get(2));
		System.out.println(num.get(4));
	}

}
