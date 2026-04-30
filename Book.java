//Task 1 - SS3
class Book{
	private String title;
	private String author;
	private String isbn; 
	private boolean available;
	
	public Book(String title, String author, String isbn, boolean available) {
		this.title = title;
		this.setAuthor(author);
		this.setIsbn(isbn);
		this.available = available; 
	}
	
	public String getTitle() {
	return title;
	}
	
	public boolean isAvailable() {
		return available; 
	}
	
	public void setAvailable(boolean available) {
		this.available = available; 
	}
	
	//Task 2 - SS3 
	// Method to borrow the books 
	public void borrowBook() {
		if (available) {
			available = false; //Set availability to false when borrowed 
			System.out.println("You have borrowed: " + title);
		} else {
			System.out.println("Sorry, the book" + title + "is not available");
		}
	}
	
	//Method to return the book 
	public void returnBook() {
		available = true; //Set availability to true when returned
		System.out.println("You have returned: " + title); 
	}
	
	public String getIsbn() {
		return isbn;
	}
	
	public void setIsbn(String isbn) {
		this.isbn = isbn; 
	}
	
	public String getAuthor() {
		return author; 
	}
	
	public void setAuthor(String author) {
		this.author = author; 
	}
}