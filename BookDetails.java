class Book {
    int bookID;
    String title, author;
    double price;

    static int count = 0;

    Book(int id, String t, String a, double p) {
        bookID = id;
        title = t;
        author = a;
        price = p;
        count++;
    }

    void display() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    void search(int id) {
        if (bookID == id) {
            System.out.println("Book Found: " + title);
        }
    }

    void search(String t) {
        if (title.equalsIgnoreCase(t)) {
            System.out.println("Book Found: " + title);
        }
    }

    Book costlier(Book b) {
        if (price > b.price)
            return this;
        else
            return b;
    }

    static void totalBooks() {
        System.out.println("Total Books Created: " + count);
    }
}

public class BookDetails {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java", "James", 500);
        Book b2 = new Book(102, "Python", "Guido", 700);
        Book b3 = new Book(103, "C Programming", "Dennis", 400);

        System.out.println("Book Details:");

        b1.display();
        b2.display();
        b3.display();

        System.out.println("\nSearching by Book ID:");
        b1.search(101);

        System.out.println("\nSearching by Title:");
        b2.search("Python");

        System.out.println("\nCostlier Book:");
        Book expensive = b1.costlier(b2);
        expensive.display();

        Book.totalBooks();
    }
}
