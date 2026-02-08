package main;
import java.util.ArrayList;
import java.util.Scanner;

public class main {
	

	
	public static void main(String[] args) {
		
		//ArrayLists
		ArrayList<book> book_database = new ArrayList<book>();
		ArrayList<book> book_database_borrowed = new ArrayList<book>();
		ArrayList<book> book_database_stored = new ArrayList<book>();
	
		//inventory object for method calls
		inventory inventory = new inventory();	
		
		//variables
		int menu_option = 0;
		boolean menu = true;
	    book current_book = null;
		Scanner user_input = new Scanner(System.in);

		
		//main menu
		while (menu == true) {
			
			//system main menu 
			System.out.println("Welcome to the Sullivan Public Library Librarian System");
			System.out.println("Menu Options:");
			System.out.println("1: Add Book");
			System.out.println("2: Borrow Book");
			System.out.println("3: Return Book");
			System.out.println("4: Search Book by Title");
			System.out.println("5: Print All Available Books");
			System.out.println("6: Exit");
			
			System.out.print("Enter menu option: ");
			menu_option = user_input.nextInt();
			
			//Add book menu
			while (menu_option == 1) {
				
				//get new book information
				current_book = inventory.addBook();
				
				//store new book inside databases
				book_database.add(current_book);
				book_database_stored.add(current_book);
				
				//reset current book memory slot and return to main menu
				current_book = null;
				menu_option = 0;
				break;
				
			}
			
			//borrow book menu
			while (menu_option == 2) {
				
				//get book to borrow
				current_book = inventory.borrowBook(book_database_stored);
				
				//remove borrowed book from current inventory and move to borrowed book list
				book_database_borrowed.add(current_book);
				book_database_stored.remove(current_book);
				System.out.println(current_book.getTitle() + " has been borrowed");
				
				//return to main menu and reset current book memory slot
				current_book = null;
				menu_option = 0;
				break;
				
			}
			
			//return book menu
			while (menu_option == 3) {
				
				//get book to return
				current_book = inventory.returnBook(book_database);
				
				//remove returned book from borrowed book list and add to current inventory list
				book_database_stored.add(current_book);
				book_database_borrowed.remove(current_book);
				System.out.println(current_book.getTitle() + " has been returned");
				
				//reset current book memory slot and return to main menu
				current_book = null;
				menu_option = 0;
				break;
				
			}
			
			//search book by title menu
			while (menu_option == 4) {
				
				//search for book and store in memory slot
				current_book = inventory.searchByTitle(book_database);
				
				System.out.println(current_book);
				menu_option = 0;
				break;
				
			}
			
			//print all available books menu
			while (menu_option == 5) {
				
				inventory.printAll(book_database);
				menu_option = 0;
				break;
				
			}
			
			while (menu_option == 6) {
				
			System.out.print("Have a good day.");
			user_input.close();
			menu = false;
			break;
				
			}
			
		}

	}

}
