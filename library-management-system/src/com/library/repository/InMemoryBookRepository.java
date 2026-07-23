package com.library.repository;

import com.library.model.Book;
import com.library.model.BookStatus;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Simple in-memory implementation of BookRepository backed by a Map.
 * Can be swapped for a JDBC/file/NoSQL implementation without touching
 * any service class, since services only depend on BookRepository.
 */
public class InMemoryBookRepository implements BookRepository {

    private final Map<String, Book> storage = new ConcurrentHashMap<>();

    @Override
    public void save(Book book) {
        storage.put(book.getBookId(), book);
    }

    @Override
    public Optional<Book> findById(String bookId) {
        return Optional.ofNullable(storage.get(bookId));
    }

    @Override
    public List<Book> findAll() {
        return List.copyOf(storage.values());
    }

    @Override
    public List<Book> findAvailable() {
        return storage.values().stream()
                .filter(b -> b.getStatus() == BookStatus.AVAILABLE)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(String bookId) {
        return storage.containsKey(bookId);
    }
}
