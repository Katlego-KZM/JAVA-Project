import java.util.Scanner;

public class Main{
	public static void main(String[] args) {
		//Create Library Management System 
		LibraryManagementSystem librarySystem = new LibraryManagementSystem(); 
		
		//Enter 10 African Books
		Book[] books = new Book[10];
		books[0] = new Book("Things Fall Apart", "Chinua Achebe", "978-0385474542", true);
		books[1] = new Book("The Palm-Wine Drinkard","Amos Tutuola","978-0571198711",false);
		books[2] = new Book("The Beatyful Ones Are Not Yet Born","Ayi Kwei Armah","978-0435900132",true);
		books[3] = new Book("The Lion and the Jewel","Wole Soyinka","978-0199110831",true);
		books[4] = new Book("Waiting for the Barbarians","J.M. Coetzee","978-0199110824",true);
		books[5] = new Book("Americanah","Chimamanda Ngozi Adichie","978-0199110848",false);
		books[6] = new Book("No Longer Strangers","Binyavanga Wainaina","978-0199110855",false);
		books[7] = new Book("A Fine Day to Die","Nthikeng Mohale","978-0199110862",true);
		books[8] = new Book("The Journey of the Baobab","David Diop","978-0199110879",false);
		books[9] = new Book("Akata Witch","Nnedi Okorafor","978-0199110886",true);
		
		//Enter 10 Library Users 
		LibraryUser[] users = new LibraryUser[10];
		users[0] = new LibraryUser("Zwavhudi Kwinda","02511");
		users[1] = new LibraryUser("Amagile Macanda","67890");
		users[2] = new LibraryUser("Tracy McLeod","34567");
		users[3] = new LibraryUser("Lauryn Pillay","90123");
		users[4] = new LibraryUser("Matamela Makhado","45678");
		users[5] = new LibraryUser("Lerato Makgato", "34781");
		users[6] = new LibraryUser("Azanda Nyangintsimbi", "90567");
		users[7] = new LibraryUser("Mpho Majoro", "01578");
		users[8] = new LibraryUser("Sarah Ross","95602");
		users[9] = new LibraryUser("Boledi Baloyi", "53810");
		
		//Add books to the library system
		for (Book book : books) {
			librarySystem.addBook(book);
		}
		
		for (LibraryUser user:users) {
			librarySystem.addUser(user);
		}
		
		//Test borrowing and returning books - Task 3 (SS3)
		users[0].borrowBook(books[3]);
		System.out.println("User: " + users[0].getName() + ",Book:" + books[3].getTitle());
		System.out.println("Book Availability:" + books[3].isAvailable());
		
		users[5].borrowBook(books[7]);
		System.out.println("User:" + users[5].getName() + ",Book: " + books[7].getTitle());
		System.out.println("Book availability: " + books[7].isAvailable());
		
		users[0].returnBook(books[3]);
		System.out.println("Book Availability after return: " + books[3]);
		//Book availability after return 
		System.out.println("Book Availability after return: " + books[3].isAvailable());
		
		//Testing search for a book
		Book foundBook = librarySystem.searchBookByTitle("The Beatyful Ones Are Not Yet Born");
		if (foundBook != null) {
			System.out.println("Found Book: " + foundBook.getTitle());
		} else {
			System.out.println("Book not found");
		}
		
		//Search for user testing 
		LibraryUser foundUser = librarySystem.searchUserByID("01578");
		if (foundUser != null) {
			System.out.println("Found user: " + foundUser.getName());
		} else {
			System.out.println("User not found.");
		}
		//Testing searching for non-existent book
		Book notFoundBook = librarySystem.searchBookByTitle("");
		if (notFoundBook != null) {
			System.out.println("Found book: " + notFoundBook.getTitle());
		} else {
			System.out.println("Book not found");
		}
		
		//Interactive menu 
		Scanner scanner = new Scanner(System.in);
		boolean exit = false;
		
		while(!exit) {
			System.out.println("Library Management System");
			System.out.println("1. Add a new book");
			System.out.println("2. Display all books");
			System.out.println("3. Add a new user");
			System.out.println("4. Display all users");
			System.out.println("5. Borrowing a book");
			System.out.println("6. Returning a book");
			System.out.println("7. Exit");
			System.out.println("Choose an option:");
			
			int choice = scanner.nextInt();
			scanner.nextLine(); 
			
			if (choice == 1) { //Adding a new book
				System.out.println("Enter book title:");
				String title = scanner.nextLine();
				System.out.println("Enter book author:");
				String author = scanner.nextLine(); 
				System.out.println("Enter book ISBN:");
				String isbn = scanner.nextLine(); 
				librarySystem.addBook(new Book(title, author, isbn, true));
				System.out.println("Book added successfully.");
			} else if 
			
			(choice == 2) { //Display all books
				librarySystem.displayBooks(); 
			} else if 
			
			(choice == 3) {//Add a new user
				System.out.println("Enter user name:");
				String userName = scanner.nextLine();
				System.out.println("Enter user ID:");
				String userId = scanner.nextLine();
				librarySystem.addUser(new LibraryUser(userName, userId));
				System.out.println("User added successfully.");
			} else if
			
			(choice == 4) {//Display all users 
				librarySystem.displayUsers();	
			} else if
			
			(choice == 5) { //Borrow a book
				System.out.println("Enter user ID:");
				String borrowUserId = scanner.nextLine();
				LibraryUser borrowUser = librarySystem.searchUserByID(borrowUserId);
				if(borrowUser != null) {
					System.out.println("Enter book title to borrow:");
					String borrowTitle = scanner.nextLine();
					Book borrowBook = librarySystem.searchBookByTitle(borrowTitle);
					if (borrowBook != null) {
						if (borrowBook.isAvailable()) {
							borrowUser.borrowBook(borrowBook);
							System.out.println("Book borrowed successfully.");
						} else {
							System.out.println("Book is not available.");
						} 
						} else {
							System.out.println("Book not found.");
						}
						} else {
							System.out.println("User not found.");
						}
			} else if
		
				(choice == 6) { //Return a book
						System.out.println("Enter user ID:");
						String returnUserId = scanner.nextLine();
						LibraryUser returnUser = librarySystem.searchUserByID(returnUserId);
						if (returnUser != null) {
							System.out.println("Enter book title to return:");
							String returnTitle = scanner.nextLine();
							Book returnBook = librarySystem.searchBookByTitle(returnTitle);
							if (returnBook != null) {
								returnUser.returnBook(returnBook);
								System.out.println("Book returned successfully.");
							} else {
								System.out.println("Book not found.");
							}
							} else {
								System.out.println("User not found.");
							}
							
						} else if 
				
				(choice == 7) { //Exit
						exit = true;
						System.out.println("Exiting the system. Goodbye!");
						} else {
							System.out.println("Invalid option. Please try again.");
						}
						
					}
		scanner.close(); 
				}
	}