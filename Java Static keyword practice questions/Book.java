public class Book {

    // Instance variables
    String ISBN;
    String title;
    String author;

    // Static variable
    static int totalBooks = 0;

    // Static block
    static {
        System.out.println("Library System is Ready!");
        System.out.println("------------------------");
    }

    // Constructor
    Book(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;

        totalBooks++;
    }

    // Display book details
    void display() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("------------------------");
    }

    // Static method
    static void displayTotalBooks() {
        System.out.println("Total Books: " + totalBooks);
    }

    public static void main(String[] args) {

        Book b1 = new Book("ISBN101", "Java Programming", "James");
        Book b2 = new Book("ISBN102", "Python Basics", "Guido");
        Book b3 = new Book("ISBN103", "C Programming", "Dennis");

        b1.display();
        b2.display();
        b3.display();

        displayTotalBooks();
    }
}