package library;


		import java.util.HashMap;//it will store book record
		import java.util.Scanner;//user se input lega

		class Book {
		    int id;
		    String name;
		    String author;
		    double price;
		    
             //construtor
		    
		    Book(int id, String name, String author, double price) {
		        this.id = id;
		        this.name = name;
		        this.author = author;
		        this.price = price;
		    }
// display method
		    void display() {
		        System.out.println("Book ID: " + id);
		        System.out.println("Book Name: " + name);
		        System.out.println("Author: " + author);
		        System.out.println("Price: " + price);
		    }
		}

		public class LibraryManagementSystem {

		    static HashMap<Integer, Book> books = new HashMap<>();
		    static Scanner sc = new Scanner(System.in);
          //add book method
		    static void addBook() {
		        System.out.print("Enter Book ID: ");
		        int id = sc.nextInt();
		        sc.nextLine();

		        if (books.containsKey(id)) {
		            System.out.println("Book already exists!");
		            return;
		        }

		        System.out.print("Enter Book Name: ");
		        String name = sc.nextLine();

		        System.out.print("Enter Author Name: ");
		        String author = sc.nextLine();

		        System.out.print("Enter Price: ");
		        double price = sc.nextDouble();

		        if (price <= 0) {
		            System.out.println("Invalid Price!");
		            return;
		        }

		        Book b = new Book(id, name, author, price);
		        books.put(id, b);

		        System.out.println("Book added successfully!");
		    }
		    
		    // display book

		    static void displayBooks() {
		        if (books.isEmpty()) {
		            System.out.println("No books available!");
		            return;
		        }

		        for (Book b : books.values()) {
		            b.display();
		            System.out.println("----------------");
		        }
		    }

		    static void searchBook() {
		        System.out.print("Enter Book ID: ");
		        int id = sc.nextInt();

		        Book b = books.get(id);

		        if (b != null) {
		            b.display();
		        } else {
		            System.out.println("Book not found!");
		        }
		    }

		    static void updateBook() {
		        System.out.print("Enter Book ID: ");
		        int id = sc.nextInt();
		        sc.nextLine();

		        Book b = books.get(id);

		        if (b != null) {
		            System.out.print("Enter New Book Name: ");
		            b.name = sc.nextLine();

		            System.out.print("Enter New Author: ");
		            b.author = sc.nextLine();

		            System.out.print("Enter New Price: ");
		            double price = sc.nextDouble();

		            if (price > 0) {
		                b.price = price;
		                System.out.println("Book updated successfully!");
		            } else {
		                System.out.println("Invalid Price!");
		            }
		        } else {
		            System.out.println("Book not found!");
		        }
		    }

		    static void deleteBook() {
		        System.out.print("Enter Book ID: ");
		        int id = sc.nextInt();

		        if (books.containsKey(id)) {
		            books.remove(id);
		            System.out.println("Book deleted successfully!");
		        } else {
		            System.out.println("Book not found!");
		        }
		    }

		    public static void main(String[] args) {
          //do while and switch case
		        int choice;

		        do {
		            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
		            System.out.println("1. Add Book");
		            System.out.println("2. Display Books");
		            System.out.println("3. Search Book");
		            System.out.println("4. Update Book");
		            System.out.println("5. Delete Book");
		            System.out.println("6. Exit");

		            System.out.print("Enter your choice: ");
		            choice = sc.nextInt();

		            switch (choice) {
		                case 1:
		                    addBook();
		                    break;

		                case 2:
		                    displayBooks();
		                    break;

		                case 3:
		                    searchBook();
		                    break;

		                case 4:
		                    updateBook();
		                    break;

		                case 5:
		                    deleteBook();
		                    break;

		                case 6:
		                    System.out.println("Thank you!");
		                    break;

		                default:
		                    System.out.println("Invalid choice!");
		            }

		        } while (choice != 6);

		        sc.close();
		    
		

	}

}
