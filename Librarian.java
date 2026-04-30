//Task 1 - SS3 
import java.util.ArrayList;

public class Librarian{
	private String name; //Name of the librarian 
	private String librarianID; //ID of the librarian
	private ArrayList<Book> managedBooks; //Lists of books managed by the librarian 
	private ArrayList<LibraryUser> managedUsers;
	
	//Constructor 
	public Librarian(String name, String librarianID) {
		this.setName(name);
		this.setLibrarianID(librarianID);
		this.managedBooks = new ArrayList<>();
		this.managedUsers = new ArrayList <>(); 
	}
	
	//Method to add a book 
	public void addBook(Book book) {
		managedBooks.add(book);
		System.out.println("Book added: " + book.getTitle());
	}
	
	//Method to remove a book 
	public void removeBook(Book book) {
		managedBooks.remove(book); 
		System.out.println("Book removed: " + book.getTitle());
	}
	
	//Method to add a user
	public void addUser(LibraryUser user) {
		managedUsers.add(user);
		System.out.println("User added: " + user.getName());
	}
	
	//Method to remove a user 
	public void removeUser(LibraryUser user) {
		managedUsers.remove(user);
		System.out.println("User removed:" + user.getName());
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getLibrarianID() {
		return librarianID;
	}
	
	public void setLibrarianID(String librarianID) {
		this.librarianID = librarianID; 
	}
}