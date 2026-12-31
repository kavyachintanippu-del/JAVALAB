class Book {
    String title;
    String author;
    double price;

    // 1. Default Constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // 2. Parameterized Constructor
    Book(String t, String a) {
        title = t;
        author = a;
        price = 500.0;
    }

    // 3. Overloaded Constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }
}

// Driver Class
public class solution {
    public static void main(String[] args) {

        // Default Constructor
        Book b1 = new Book();

        // Parameterized Constructor
        Book b2 = new Book("Java", "James Gosling");

        // Overloaded Constructor
        Book b3 = new Book("Python", "Guido", 750.0);

        b1.display();
        b2.display();
        b3.display();
    }
}