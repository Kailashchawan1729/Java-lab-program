class Book {
    int bookId;
    String title;
    String author;
    double price;

    static int bookCount = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        bookCount++;
    }

    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs. " + price);
    }

  
    void search(int id) {
        if (bookId == id) {
            System.out.println("Book found: " + title);
        } else {
            System.out.println("Book ID not found.");
        }
    }

   
    void search(String bookTitle) {
        if ( title==bookTitle) {
            System.out.println("Book found: " + title);
        } else {
            System.out.println("Book title not found.");
        }
    }


    Book costlierBook(Book other) {
        if (this.price >= other.price) {
            return this;
        } else {
            return other;
        }
    }

    public static void main(String[] args) {
        Book b1 = new Book(101, "Java Basics", "James", 450);
        Book b2 = new Book(102, "Python Basics", "Guido", 550);

        System.out.println("Book 1:");
        b1.display();
        System.out.println();
        System.out.println("Book 2:");
        b2.display();

        System.out.println("\nSearch results:");
        b1.search(101);
        b2.search("Python Basics");

        Book costlier = b1.costlierBook(b2);
        System.out.println("\nCostlier book:");
        costlier.display();

        System.out.println("\nTotal books created: " + Book.bookCount);
    }
}