package com.library.service;

import com.library.exception.BookNotFoundException;
import com.library.exception.DuplicateEntityException;
import com.library.model.Book;
import com.library.repository.BookRepository;

import java.util.List;

/**
 * Default CatalogService implementation. Depends on the BookRepository
 * abstraction only (Dependency Inversion Principle) so the underlying
 * storage can change without any change here.
 */
public class LibraryCatalogService implements CatalogService {

    private final BookRepository bookRepository;

    public LibraryCatalogService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Book addBook(String bookId, String title, String author, String isbn) {
        if (bookRepository.existsById(bookId)) {
            throw new DuplicateEntityException("Book already exists with id: " + bookId);
        }
        Book book = new Book(bookId, title, author, isbn);
        bookRepository.save(book);
        return book;
    }

    @Override
    public Book getBook(String bookId) {
        return bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));
    }

    @Override
    public List<Book> listAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public List<Book> listAvailableBooks() {
        return bookRepository.findAvailable();
    }
}
