package com.library.repository;

import com.library.model.Book;

import java.util.List;
import java.util.Optional;

/**
 * Abstraction over Book persistence.
 * Higher-level services depend on this interface, not a concrete storage
 * mechanism (Dependency Inversion Principle). Swapping in a DB-backed
 * implementation later requires no change to service code.
 */
public interface BookRepository {

    void save(Book book);

    Optional<Book> findById(String bookId);

    List<Book> findAll();

    List<Book> findAvailable();

    boolean existsById(String bookId);
}
