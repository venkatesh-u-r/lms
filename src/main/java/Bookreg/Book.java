package Bookreg;

public class Book {

	private String bkIsbn;
	private String author;
	private String title;
	private String yearpub;
	
	
	@Override
	public String toString() {
		return "Book [bkIsbn=" + bkIsbn + ", author=" + author + ", title=" + title + ", yearpub=" + yearpub + "]";
	}
	public Book(String bkIsbn, String author, String title, String yearpub) {
		super();
		this.bkIsbn = bkIsbn;
		this.author = author;
		this.title = title;
		this.yearpub = yearpub;
	}
	public String getBkIsbn() {
		return bkIsbn;
	}
	public void setBkIsbn(String bkIsbn) {
		this.bkIsbn = bkIsbn;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getYearpub() {
		return yearpub;
	}
	public void setYearpub(String yearpub) {
		this.yearpub = yearpub;
	}
	

}
