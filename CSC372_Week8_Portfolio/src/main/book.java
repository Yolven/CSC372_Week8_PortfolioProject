package main;

public class book {
	
	//elements
	String title = "t";
	int id = 0;
	private long ISBN = 0;
	int pages = 0;
	

	//constructor
	public book(int id, String title,long ISBN, int pages) {
		
		this.id = id;
		this.title = title;
		this.ISBN = ISBN;
		this.pages = pages;
		
		
	}
	
	public String getTitle() {
		
		return title;
		
	}

	//get/set private ISBN
	public long getISBN() {
		return ISBN;
	}


	public void setISBN(long iSBN) {
		ISBN = iSBN;
	}
	
	public String toString() {
		
		return "Title: " + title + " " + "ID: " + id + " " + "ISBN: " + ISBN + " " + "Book pages: " + pages + " ";
	}

}
