package com.example.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

// Use Mockito extension to enable @Mock and @InjectMocks
@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    // Creates a "fake" version of the BookRepository
    @Mock
    private BookRepository bookRepository;

    // Injects the mock repository into our service
    @InjectMocks
    private BookService bookService;

    @Test
    void testAddBook_Success() {
        // 1. Arrange
        
        // Define what the mock repository should do when save() is called
        // We simulate the repository setting an ID
        Book savedBook = new Book("1984", "George Orwell");
        savedBook.setId(1L);
        
        when(bookRepository.save(any(Book.class))).thenReturn(savedBook);

        // 2. Act
        Book result = bookService.addBook("1984", "George Orwell");

        // 3. Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("1984", result.getTitle());
    }

    @Test
    void testAddBook_Failure_EmptyTitle() {
        // 1. Arrange (no arrangement needed)

        // 2. Act & 3. Assert
        // Verify that an IllegalArgumentException is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            bookService.addBook("", "George Orwell");
        });
    }

    @Test
    void testFindBooksByTitle_Success() {
        // 1. Arrange
        Book foundBook = new Book("Dune", "Frank Herbert");
        foundBook.setId(1L);
        List<Book> mockResponse = List.of(foundBook);

        // Define what the mock repository should return
        when(bookRepository.findByTitle("Dune")).thenReturn(mockResponse);

        // 2. Act
        List<Book> results = bookService.findBooksByTitle("Dune");

        // 3. Assert
        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals("Dune", results.get(0).getTitle());
    }

    @Test
    void testFindBooksByTitle_NotFound() {
        // 1. Arrange
        // Define the mock to return an empty list
        when(bookRepository.findByTitle("Nonexistent Book")).thenReturn(List.of());

        // 2. Act
        List<Book> results = bookService.findBooksByTitle("Nonexistent Book");

        // 3. Assert
        assertNotNull(results);
        assertTrue(results.isEmpty());
    }
}