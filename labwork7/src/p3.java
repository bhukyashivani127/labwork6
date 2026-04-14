// Base class
class Book {
    int bookId;
    String title;
    String author;
    double price;

    // Constructor
    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }
    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
}
// Subclass
class Periodical extends Book {

    String period;   // weekly, monthly etc.

    // Constructor using super
    Periodical(int bookId, String title, String author, double price, String period) {
        super(bookId, title, author, price);
        this.period = period;
    }

    // Method to modify price
    void modifyPrice(double newPrice) {
        price = newPrice;
    }

    // Method to modify period
    void modifyPeriod(String newPeriod) {
        period = newPeriod;
    }

    void displayPeriodical() {
        displayBook();
        System.out.println("Period: " + period);
    }
}

// Main class
public class p3
 {
    public static void main(String[] args) {
        Periodical p = new Periodical(101, "Tech World", "Ravi Kumar", 200, "Monthly");
        System.out.println("Original Details:");
        p.displayPeriodical();
        // Modify price and period
        p.modifyPrice(250);
        p.modifyPeriod("Weekly");
        System.out.println("\nUpdated Details:");
        p.displayPeriodical();
    }
}