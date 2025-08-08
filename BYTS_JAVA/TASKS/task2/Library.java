import java.util.ArrayList;
import java.util.Scanner;

class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void addBook() {
        System.out.print("Enter the book ID: ");
        int bookId = sc.nextInt();
        
        sc.nextLine(); 
        System.out.print("Enter the title: ");
        String title = sc.nextLine();
        System.out.print("Enter the author: ");
        String author = sc.nextLine();
        System.out.print("Enter the department: ");
        String department = sc.nextLine();
        System.out.print("Enter the price: ");
        int price = sc.nextInt();

        books.add(new Book(bookId, title, author, department, price));
        System.out.println("Book added successfully!");
    }

    public void searchBook() {
        System.out.print("Enter the book ID to search: ");
        int bookId = sc.nextInt();
        Book book = findBookById(bookId);

        if (book != null) {
            System.out.println("Book found:");
            book.displayDetails();
        } else {
            System.out.println("No book found with the given ID.");
        }
    }

    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            System.out.println("List of books:");
            for (Book book : books) {
                book.displayDetails();
            }
        }
    }

    public void checkBookStatus() {
        System.out.print("Enter the book ID to check status: ");
        int bookId = sc.nextInt();
        Book book = findBookById(bookId);

        if (book != null) {
            System.out.println("Book is available.");
        } else {
            System.out.println("Book is not available.");
        }
    }

    public void deleteBook() {
        System.out.print("Enter the book ID to delete: ");
        int bookId = sc.nextInt();
        Book book = findBookById(bookId);

        if (book != null) {
            books.remove(book);
            System.out.println("Book deleted successfully.");
        } else {
            System.out.println("No book found with the given ID.");
        }
    }

    private Book findBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        return null;
    }
}