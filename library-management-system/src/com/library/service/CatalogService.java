package com.library.service;

import com.library.model.Book;

import java.util.List;

/**
 * Responsible only for managing the book catalog
 * (Single Responsibility Principle).
 */
public interface CatalogService {

    Book addBook(String bookId, String title, String author, String isbn);

    Book getBook(String bookId);

    List<Book> listAllBooks();

    List<Book> listAvailableBooks();
}
