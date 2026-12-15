class LibraryItem {
    static int count = 0;

    int id;
    String title;
    int year;

    // Default constructor
    LibraryItem() {
        id = 0;
        title = "Unknown";
        year = 0;
        count++;
    }

    // Parameterized constructor
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    // Copy constructor
    LibraryItem(LibraryItem obj) {
        this.id = obj.id;
        this.title = obj.title;
        this.year = obj.year;
        count++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double calculateLateFee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book obj) {
        super(obj);
        this.author = obj.author;
        this.pages = obj.pages;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    @Override
    double calculateLateFee(int days) {
        return days * 2;
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook() {
        super();
        edition = 1;
        isRestricted = true;
    }

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {

        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    ReferenceBook(ReferenceBook obj) {
        super(obj);
        this.edition = obj.edition;
        this.isRestricted = obj.isRestricted;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    @Override
    double calculateLateFee(int days) {
        return 0;
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine() {
        super();
        issueNumber = 0;
        publisher = "Unknown";
    }

    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {

        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    Magazine(Magazine obj) {
        super(obj);
        this.issueNumber = obj.issueNumber;
        this.publisher = obj.publisher;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    @Override
    double calculateLateFee(int days) {
        return days * 1;
    }
}

public class LibraryManagement {
    public static void main(String[] args) {

        Book b1 = new Book(
            101, "Java Programming", 2024, "James", 500
        );

        ReferenceBook r1 = new ReferenceBook(
            102, "Java Reference", 2025,
            "Robert", 700, 2, true
        );

        Magazine m1 = new Magazine(
            103, "Tech World", 2026, 15, "Tech Publications"
        );

        // Copy constructor demonstration
        Book b2 = new Book(b1);

        LibraryItem[] items = {b1, r1, m1, b2};

        int delayDays = 5;

        System.out.println("LIBRARY MANAGEMENT REPORT");

        for (LibraryItem item : items) {

            System.out.println("\n----------------------");

            item.display();

            if (item instanceof ReferenceBook) {
                System.out.println("Borrowing: Not Allowed");
                System.out.println("Late Fee: Rs.0");
            } else {
                System.out.println("Late Fee for " +
                    delayDays + " days: Rs." +
                    item.calculateLateFee(delayDays));
            }
        }

        System.out.println("\n----------------------");
        System.out.println("Total Library Items Created: " +
                           LibraryItem.count);
    }
}