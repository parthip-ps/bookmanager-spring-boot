package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin; // <-- 1. IMPORT ADDED

/**
 * UPDATED: Added @CrossOrigin("*") to allow requests from the HTML webpage.
 */

@RestController
@RequestMapping("/api/books") // Base path for all endpoints in this controller
public class BookController {

    private final BookService bookService;

    // @Autowired is not needed on a single constructor
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * 1. Add a book.
     * Responds to POST http://localhost:8080/api/books
     * Expects a JSON body like: { "title": "1984", "author": "George Orwell" }
     */
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        try {
            Book savedBook = bookService.addBook(book.getTitle(), book.getAuthor());
            return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            // UPDATED: Use .build() for an empty bad request response
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * 2. Search for a book by title.
     * Responds to GET http://localhost:8080/api/books/search?title=1984
     */
    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchBooks(@RequestParam String title) {
        List<Book> books = bookService.findBooksByTitle(title);
        
        if (books.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(books, HttpStatus.OK);
    }
}
