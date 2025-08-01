package javaPRJ.stuma;

public class inherit extends Payment{

	@Override
	int gpay(int amt) {
		System.out.println("hello");
		return amt;
	} 
	
	public static void main(String[] args) {
		inherit  a= new inherit();
	    System.out.println(a.gpay(200));
		
	}


}
