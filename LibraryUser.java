//Task 1 - SS3
import java.util.ArrayList;

class LibraryUser  {
    private String name;
    private String userId;
    private ArrayList<Book> borrowedBooks; // List to track borrowed books

    public LibraryUser (String name, String userId) {
        this.name = name;
        this.userId = userId;
        this.borrowedBooks = new ArrayList<>(); // Initialize the borrowed books list
    }

    public String getName() {
        return name;
    }

    public String getUserId() {
        return userId; // Corrected method name to getUser Id
    }

    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks; // Return the list of borrowed books
    }

    public void borrowBook(Book book) {
        if (book.isAvailable()) {
            book.setAvailable(false);
            borrowedBooks.add(book); // Add the book to the borrowed list
            System.out.println(name + " borrowed " + book.getTitle());
        } else {
            System.out.println(book.getTitle() + " is not available.");
        }
    }

    public void returnBook(Book book) {
        if (borrowedBooks.remove(book)) { // Remove the book from the borrowed list
            book.setAvailable(true);
            System.out.println(name + " returned " + book.getTitle());
        } else {
            System.out.println(name + " did not borrow " + book.getTitle());
        }
    }
}