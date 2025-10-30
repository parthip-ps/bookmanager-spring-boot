package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * 1. Adds a new book.
     */
    public Book addBook(String title, String author) {
        if (title == null || title.trim().isEmpty() || author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Title and Author cannot be empty");
        }
        Book newBook = new Book(title, author);
        return bookRepository.save(newBook);
    }

    /**
     * 2. Searches for books by title.
     */
    public List<Book> findBooksByTitle(String title) {
        if (title == null) {
            throw new IllegalArgumentException("Title cannot be null");
        }
        return bookRepository.findByTitle(title);
    }
}