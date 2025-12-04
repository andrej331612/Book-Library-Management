package mk.ukim.finki.wp.lab.controller;

import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.service.AuthorService;
import mk.ukim.finki.wp.lab.service.BookService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    @GetMapping
    public String getBooksPage(@RequestParam(required = false) String error,
                               @RequestParam(required = false) String text, // Added search text parameter
                               @RequestParam(required = false) Double rating, // Added rating parameter
                               Model model) {

        List<Book> books;

        if (text != null && !text.isEmpty()) {
            double minRating = (rating != null) ? rating : 0.0;
            books = bookService.searchBooks(text, minRating);
        } else {

            books = bookService.listAll();
        }

        List<Author> authors = authorService.findAll();

        model.addAttribute("books", books);
        model.addAttribute("authors", authors);

        model.addAttribute("searchText", text);
        model.addAttribute("searchRating", rating);


        if (error != null) {
            model.addAttribute("hasError", true);
            model.addAttribute("error", error);
        }
        return "listBooks";
    }

    @PostMapping("/add")
    public String saveBook(@RequestParam String title,
                           @RequestParam String genre,
                           @RequestParam Double averageRating,
                           @RequestParam Long authorId) {
        bookService.save(title, genre, averageRating, authorId);
        return "redirect:/books";
    }

    @PostMapping("/edit/{bookId}")
    public String editBook(@PathVariable Long bookId,
                           @RequestParam String title,
                           @RequestParam String genre,
                           @RequestParam Double averageRating,
                           @RequestParam Long authorId) {
        bookService.update(bookId, title, genre, averageRating, authorId);
        return "redirect:/books";
    }

    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteById(id);
        return "redirect:/books";
    }

    @GetMapping("/book-form/{id}")
    public String getEditBookForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);

        if (book == null) {
            return "redirect:/books?error=BookNotFound";
        }

        List<Author> authors = authorService.findAll();
        model.addAttribute("authors", authors);
        model.addAttribute("book", book);
        return "book-form";
    }

    @GetMapping("/book-form")
    public String getAddBookPage(Model model) {
        List<Author> authors = authorService.findAll();
        model.addAttribute("authors", authors);
        return "book-form";
    }
}