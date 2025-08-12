// File: Main.java
import java.util.*;

abstract class Book {
    private String title;
    private String author;
    private boolean isBorrowed;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isBorrowed() { return isBorrowed; }

    public void borrowBook() { isBorrowed = true; }
    public void returnBook() { isBorrowed = false; }

    public abstract void displayInfo();
}

class FictionBook extends Book {
    public FictionBook(String title, String author) {
        super(title, author);
    }
    @Override
    public void displayInfo() {
        System.out.println("[Fiction] " + getTitle() + " by " + getAuthor());
    }
}

class Library {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) { books.add(book); }
    public void showAvailableBooks() {
        books.stream().filter(b -> !b.isBorrowed()).forEach(Book::displayInfo);
    }
}

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new FictionBook("Harry Potter", "J.K. Rowling"));
        library.addBook(new FictionBook("The Hobbit", "J.R.R. Tolkien"));

        System.out.println("Available books:");
        library.showAvailableBooks();
    }
}
