package mk.ukim.finki.wp.lab.service.impl;

import java.util.List;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.repository.BookRepository;
import mk.ukim.finki.wp.lab.repository.impl.AuthorRepository;
import mk.ukim.finki.wp.lab.service.BookService;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> listAll() {
        return bookRepository.findAll();
    }

    @Override
    public List<Book> searchBooks(String text, Double rating) {
        return bookRepository.searchBooks(text, rating);
    }

    @Override
    public Book findById(Long id) {
        return DataHolder.books.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public void save(String title, String genre, Double averageRating, Long authorId) {
        Author author = new AuthorRepository().findById(authorId);
        Long id = DataHolder.books.stream()
                .mapToLong(Book::getId)
                .max()
                .orElse(0L) + 1;
        Book book = new Book(id, title, genre, averageRating, author);
        DataHolder.books.add(book);
    }

    @Override
    public void update(Long id, String title, String genre, Double averageRating, Long authorId) {
        Book book = findById(id);
        if (book != null) {
            book.setTitle(title);
            book.setGenre(genre);
            book.setAverageRating(averageRating);
            book.setAuthor(new AuthorRepository().findById(authorId));
        }
    }

    @Override
    public void deleteById(Long id) {
        DataHolder.books.removeIf(book -> book.getId().equals(id));
    }

}
