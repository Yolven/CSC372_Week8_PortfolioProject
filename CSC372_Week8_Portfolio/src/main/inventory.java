package main;

import java.util.ArrayList;
import java.util.Scanner;

public class inventory {

		//variables
		book book_new = null;
		int new_id = 0;
		String new_title = "t";
		long new_ISBN = 0;
		int new_pages = 0;
		book book_current = null;
		boolean check = true;
		boolean check_duplicate = false;
		long borrow_ISBN = 0;

	//create Arraylists for database and borrowed books
	ArrayList<book> book_database = new ArrayList<book>();
	ArrayList<book> book_borrowed_books = new ArrayList<book>();
	
	public book addBook() {
		
		Scanner user_input = new Scanner(System.in);
		
		//get id for new book
		while (check != false) {
			
			try {
			
			System.out.print("Enter new book ID: ");
			new_id = user_input.nextInt();
			user_input.nextLine();
			
			if (new_id >= 111111 && new_id <= 999999) {
				
				check = false;
				
			}
			
			else {
				
				System.out.println("ID must be 6 numbers such as 123456 only");
				
			}
			
		} catch (Exception e) {
			
			System.out.println("ID must be 6 numbers such as 123456 only.");
			user_input.nextLine();
			check = true;
			
		}
			
		}
		
		//get title of new book			
		while (check != true) {
			
			try {
			
			System.out.print("Enter new book Title: ");
			new_title = user_input.nextLine();
			check = true;
			
		} catch (Exception e) {
			
			System.out.println("Error: Please contact IT.");
			user_input.nextLine();
			
		}

		}
		
		//get ISBN of new book
		while (check != false) {
			
			check_duplicate = false;
			
			try {
			
			System.out.print("Enter new book ISBN: ");
			new_ISBN = user_input.nextLong();
			user_input.nextLine();
			
		} catch (Exception e) {
			
			System.out.println("ISBN must be 13 numbers such as 1234567890123 only.");
			user_input.nextLine();
			
		}
			
		    while (check != false) {
		    	
		    	check_duplicate = false;
		    					    	
		    	if (new_ISBN >= 1111111111111l && new_ISBN <= 9999999999999l) {
		    		
		    		for (book ISBN : book_database) {
		    			
		    			if (ISBN.getISBN() == new_ISBN) {
		    				

		    				check_duplicate = true;
		    				
		    			} 
		    			
		    		}
		    		
		    		if (check_duplicate == true) {
		    			
		    			System.out.println("Error: ISBN must be unique " + new_ISBN + " " + "already in use");
		    			System.out.print("Enter new book ISBN: ");
		    			new_ISBN = user_input.nextLong();
		    			user_input.nextLine();

		    		}
		    		
		    		else {
		    			
		    			check = false;
		    			break;
		    		}

		    	}
		    	
		    	else {
		    		
		    		System.out.println("Error: ISBN must be a unique 13 digit number between 1111111111111 and 9999999999999");
		    		
		    	}
		    }
			
		}
		
		//get page amount for new book
		while (check != true) {
			
			try {
			
			System.out.print("Enter new book page amount: ");
			new_pages = user_input.nextInt();
			user_input.nextLine();
			check = true;
			
		} catch (Exception e) {
			
			System.out.println("Page number must be only numbers such as 1234567890 only.");
			user_input.nextLine();
			
		}	

		}
		
		book_new = new book(new_id, new_title, new_ISBN, new_pages);
		
		return book_new;
		
	}
	
	public book borrowBook(ArrayList<book> book_database) {
		
		//variables/user input
		boolean check_system = false;
		Scanner user_input = new Scanner(System.in);
		book_current = null;
		
		//ISBN entered (Scan book barcode or manual enter ISBN)
		System.out.print("Scan book barcode for ISBN number or manually enter: ");
		borrow_ISBN = user_input.nextLong();
		user_input.nextLine();
		
		for (book ISBN : book_database) {
			
			if (ISBN.getISBN() == borrow_ISBN) {

				book_current = ISBN;
				check_system = true;
				
			} 
			
		}
		
		if (check_system == false) {
			
			System.out.println("Book ISBN not found in system");
			
			while (check_duplicate == false) {
				
				System.out.print("Scan book barcode for ISBN number or manually enter: ");
				borrow_ISBN = user_input.nextLong();
				user_input.nextLine();
				
				for (book ISBN : book_database) {
					
					if (ISBN.getISBN() == borrow_ISBN) {

						book_current = ISBN;
						check_system = true;
						
					} 
					
				}
				
			}
			
		}
		
		return book_current;
		
	}
	
	public book returnBook(ArrayList <book> book_database_borrowed) {
		
		//variables/user input
		boolean check_system = false;
		Scanner user_input = new Scanner(System.in);
		
		//ISBN entered (Scan book barcode or manual enter ISBN)
		System.out.print("Scan book barcode for ISBN number or manually enter: ");
		borrow_ISBN = user_input.nextLong();
		user_input.nextLine();
		
		for (book ISBN : book_database_borrowed) {
			
			if (ISBN.getISBN() == new_ISBN) {

				book_current = ISBN;
				check_system = true;
				
			} 
			
		}
		
		if (check_system == false) {
			
			System.out.println("Book ISBN not found in currently borrowed books system");
			
			while (check_system == false) {
				
				System.out.print("Scan book barcode for ISBN number or manually enter: ");
				borrow_ISBN = user_input.nextLong();
				user_input.nextLine();
				
				for (book ISBN : book_database_borrowed) {
					
					if (ISBN.getISBN() == new_ISBN) {

						book_current = ISBN;
						check_system = true;
						
					} 
					
				}
				
			}
			
		}		
		
		
		return book_current;
	
	}
	
	public book printAll(ArrayList<book> book_database) {
		
		for (book iteration : book_database) {
			
			System.out.println(iteration.toString());
			
		}
		
		return book_current;

	}
	
	public book searchByTitle(ArrayList<book> book_database) {
		
		//variables and user input
		String search_for = "t";
		boolean found = false;
		Scanner user_input = new Scanner(System.in);
		
		//get user input on book to look for
		System.out.print("Enter title of book to look for: ");
		search_for = user_input.nextLine();
		
		for (book book_in_database : book_database) {
			
			if (book_in_database.getTitle().equalsIgnoreCase(search_for)) {
				
				book_current = book_in_database;
				found = true;
			}
			
		}
		
		if (found = false) {
			
			System.out.println("Book not found");
		}
		
		return book_current;
			
	}

}