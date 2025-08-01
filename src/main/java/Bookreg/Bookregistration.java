package Bookreg;

import java.util.HashMap;
import java.util.Scanner;

public class Bookregistration {
    private HashMap<String, Book> bk = new HashMap<>();
Scanner sc = new Scanner(System.in);
    // Add Book
    void addBook() {
        System.out.print("Enter ISBN: ");
        String isbn = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Year: ");
        String year = sc.nextLine();

        if (!bk.containsKey(isbn)) {
            Book b = new Book(isbn, author, title, year);
            bk.put(isbn, b);
            System.out.println("Added Successfully!");
        } else {
            System.out.println("Book Already Exists.");
        }
    }

    // Remove Book
    void removeBook(String isbn) {
        if (bk.containsKey(isbn)) {
            bk.remove(isbn);
            System.out.println("Removed Successfully!");
        } else {
            System.out.println("No Book Found.");
        }
    }

    // Search Book
    Book search(String isbn) {
        return bk.get(isbn);
    }

    // Display All Books
    void printAll() {
        if (bk.isEmpty()) {
            System.out.println("Library is empty.");
        } else {
            bk.forEach((key, book) -> System.out.println(book));
        }
    }
}
