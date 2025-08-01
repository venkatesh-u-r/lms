package Bookreg;

import java.util.Scanner;


public class Library {

	public static void main(String[] args) {
		Bookregistration lib = new Bookregistration();
		Scanner sc =new Scanner(System.in);
		
		while(true){
			
			System.out.println("\n1. Add the Book");
			
			System.out.println("\n2. Remove the Book");
			
			System.out.println("\n3. Search the Book");
			
			System.out.println("\n4. Display the Book");
			System.out.println("\n5. Exit");
			int ch = sc.nextInt();
			sc.nextLine();
			switch(ch) {
			case 1:{
				lib.addBook();
				break;
			}
			case 2:{
				System.out.println("Enter the Isbn");
				String id= sc.nextLine();
				lib.removeBook(id);
				break;
	
			}
			case 3:{
				System.out.println("Enter the Isbn");
				String id= sc.nextLine();
				System.out.println(lib.search(id)); 
				break;
			}
			
			case 4 :{
				lib.printAll();
				break;
			}
			
			case 5:{
				System.exit(0);
				break;
				
			}
			
			default:
				sc.close();
				throw new IllegalArgumentException("unexpected");
			
			}
		}
		
		
	}

}
