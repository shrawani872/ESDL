import java.util.Scanner;

// Book class
class Book {
    // Attributes
    private String title;
    private String author;
    private double price;

    // Constructor 1: Title only
    public Book(String t) {
        title = t;
        author = "Unknown";
        price = 0;
    }

    // Constructor 2: Title and Author
    public Book(String t, String a) {
        title = t;
        author = a;
        price = 0;
    }

    // Constructor 3: Title, Author, and Price
    public Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    // Method to display details
    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println(); // For spacing
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Book 1: Title only
        System.out.print("Enter title for Book 1: ");
        String title1 = scanner.nextLine();
        Book book1 = new Book(title1);

        // Book 2: Title and Author
        System.out.print("Enter title for Book 2: ");
        String title2 = scanner.nextLine();
        System.out.print("Enter author for Book 2: ");
        String author2 = scanner.nextLine();
        Book book2 = new Book(title2, author2);

        // Book 3: Title, Author, and Price
        System.out.print("Enter title for Book 3: ");
        String title3 = scanner.nextLine();
        System.out.print("Enter author for Book 3: ");
        String author3 = scanner.nextLine();
        System.out.print("Enter price for Book 3: ");
        double price3 = scanner.nextDouble();
        Book book3 = new Book(title3, author3, price3);

        // Displaying book details
        System.out.println("\nBook Details:");
        book1.displayDetails();
        book2.displayDetails();
        book3.displayDetails();

        scanner.close();
    }
}
