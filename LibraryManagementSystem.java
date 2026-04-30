import java.util.ArrayList;

class LibraryManagementSystem {
	private ArrayList <Book> books;
	private ArrayList <LibraryUser> users;
	
	public LibraryManagementSystem() {
		books = new ArrayList <>();
		users = new ArrayList <>(); 
	}
	
	public void addBook(Book book) {
		books.add(book);
	}
	
	public void addUser (LibraryUser user) {
		users.add(user);
	}
	
	public Book searchBookByTitle(String title){
		for (Book book : books) {
			if (book.getTitle().equalsIgnoreCase(title)) {
				return book; 
			}
		}
		return null; 
	}
	
	//Method names 
	public LibraryUser searchUserByID(String userId) {
		for (LibraryUser user:users) {
			if (user.getUserId().equals(userId)) {
				return user; 
			}
		}
		return null; 
	} 
	
	public void displayUsers() {
		for (LibraryUser user: users) {
			System.out.println("User ID:"+ user.getUserId() +",Name: "+ user.getName());
		}
	}
	
	public void displayBooks(){
		for (Book book : books) {
			System.out.println("Title: " + book.getTitle() + ",Avaliable: " + book.isAvailable());
		}
	}
	
	//Method to display user details 
	public void displayUserDetails() {
		for (LibraryUser user : users) {
			System.out.println("User ID: " + user.getUserId());
			System.out.println("Name: " + user.getName());
			System.out.println("Borrowed books: ");
			for (Book book : user.getBorrowedBooks()) {
				System.out.println("-" + book.getTitle());
			}
			System.out.println("---");
		}
	}
}