package mk.ukim.finki.wp.lab.bootstrap;
import java.util.ArrayList;
import java.util.List;

import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.model.BookReservation;

public class DataHolder {
    public static List<Author> authors = new ArrayList<>() {{
        add(new Author(1L, "John", "Doe", "USA", "Biography of John Doe"));
        add(new Author(2L, "Jane", "Austen", "UK", "Biography of Jane Austen"));
        add(new Author(3L, "Mark", "Twain", "USA", "Biography of Mark Twain"));
    }};

    public static List<Book> books = new ArrayList<>() {{
        add(new Book(1L, "Book1", "Fantasy", 4.5, authors.get(0)));
        add(new Book(2L, "Book2", "Science", 4.0, authors.get(1)));
        add(new Book(3L, "Book3", "History", 3.5, authors.get(2)));
        add(new Book(4L, "Book4", "Drama", 4.2, authors.get(0)));
        add(new Book(5L, "Book5", "Fiction", 3.9, authors.get(1)));
        add(new Book(6L, "Book6", "Mystery", 4.8, authors.get(2)));
        add(new Book(7L, "Book7", "Romance", 3.7, authors.get(0)));
        add(new Book(8L, "Book8", "Biography", 4.1, authors.get(1)));
        add(new Book(9L, "Book9", "Adventure", 4.3, authors.get(2)));
        add(new Book(10L, "Book10", "Horror", 3.4, authors.get(0)));
    }};


    public static List<BookReservation> reservations = new ArrayList<>();
}
