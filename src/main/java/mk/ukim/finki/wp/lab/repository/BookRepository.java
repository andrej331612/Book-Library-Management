package mk.ukim.finki.wp.lab.repository;

import java.util.List;
import mk.ukim.finki.wp.lab.model.Book;

public interface BookRepository {
    List<Book> findAll();
    List<Book> searchBooks(String text, Double rating);
}