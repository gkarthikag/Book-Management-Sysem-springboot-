package org.example.bookmanagement.controller;

import org.example.bookmanagement.model.Book;
import org.example.bookmanagement.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Create
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        return ResponseEntity.ok(bookService.addBook(book));
    }

    // Read all
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    // Read by id
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Integer id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Integer id, @RequestBody Book book) {
        return ResponseEntity.ok(bookService.updateBook(id, book));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Integer id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    // Search by author
    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchByAuthor(@RequestParam String author) {
        return ResponseEntity.ok(bookService.findByAuthor(author));
    }

    // Filter by price (cheaper than given price)
    @GetMapping("/filter")
    public ResponseEntity<List<Book>> filterByPrice(@RequestParam Double price) {
        return ResponseEntity.ok(bookService.findByPriceLessThan(price));
    }

    // Bonus - total count
    @GetMapping("/count")
    public ResponseEntity<Long> countBooks() {
        return ResponseEntity.ok(bookService.countBooks());
    }

    // Bonus - most expensive
    @GetMapping("/most-expensive")
    public ResponseEntity<Book> mostExpensiveBook() {
        return bookService.mostExpensiveBook()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());
    }
}
