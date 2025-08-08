class Book {
    private int bookId;
    private String title;
    private String author;
    private String department;
    private int price;

    public Book(int bookId, String title, String author, String department, int price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.department = department;
        this.price = price;
    }

    public int getBookId() {
        return bookId;
    }

    public void displayDetails() {
        System.out.println("*************************************\n");
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Department: " + department);
        System.out.println("Price: " + price);
        System.out.println("*************************************\n");
    }
}