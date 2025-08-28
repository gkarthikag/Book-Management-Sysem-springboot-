package org.example.bookmanagement.service;

import org.example.bookmanagement.model.Book;
import org.example.bookmanagement.Exception.BookNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class BookService {
    private static final List<Book> books = new ArrayList<>();
    private static final AtomicInteger idGenerator = new AtomicInteger(0);

    static {
        books.add(new Book(idGenerator.incrementAndGet(), "Clean Code", "Robert C. Martin", 450.0));
        books.add(new Book(idGenerator.incrementAndGet(), "Effective Java", "Joshua Bloch", 550.0));
        books.add(new Book(idGenerator.incrementAndGet(), "Java Concurrency in Practice", "Brian Goetz", 600.0));
        books.add(new Book(idGenerator.incrementAndGet(), "Spring in Action", "Craig Walls", 500.0));
    }

    public Book addBook(Book book) {
        int id = idGenerator.incrementAndGet();
        book.setId(id);
        books.add(book);
        return book;
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public Book getBookById(Integer id) {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException("Book with id " + id + " not found"));
    }

    public Book updateBook(Integer id, Book updated) {
        Book existing = getBookById(id);
        if (updated.getTitle() != null) existing.setTitle(updated.getTitle());
        if (updated.getAuthor() != null) existing.setAuthor(updated.getAuthor());
        if (updated.getPrice() != null) existing.setPrice(updated.getPrice());
        return existing;
    }

    public void deleteBook(Integer id) {
        boolean removed = books.removeIf(b -> b.getId().equals(id));
        if (!removed) {
            throw new BookNotFoundException("Book with id " + id + " not found");
        }
    }

    public List<Book> findByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor() != null && b.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    public List<Book> findByPriceLessThan(Double price) {
        return books.stream()
                .filter(b -> b.getPrice() != null && b.getPrice() < price)
                .collect(Collectors.toList());
    }

    public long countBooks() {
        return books.size();
    }

    public Optional<Book> mostExpensiveBook() {
        return books.stream().max(Comparator.comparingDouble(b -> b.getPrice() == null ? 0.0 : b.getPrice()));
    }
}
