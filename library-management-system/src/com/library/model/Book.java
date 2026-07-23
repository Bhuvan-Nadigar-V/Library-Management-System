package com.library.model;

import java.util.Objects;

/**
 * Represents a single physical book copy in the library catalog.
 * Holds only data + basic invariants about itself (Single Responsibility).
 */
public class Book {

    private final String bookId;
    private final String title;
    private final String author;
    private final String isbn;
    private BookStatus status;

    public Book(String bookId, String title, String author, String isbn) {
        this.bookId = Objects.requireNonNull(bookId, "bookId cannot be null");
        this.title = Objects.requireNonNull(title, "title cannot be null");
        this.author = Objects.requireNonNull(author, "author cannot be null");
        this.isbn = Objects.requireNonNull(isbn, "isbn cannot be null");
        this.status = BookStatus.AVAILABLE;
    }

    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public BookStatus getStatus() {
        return status;
    }

    public boolean isAvailable() {
        return status == BookStatus.AVAILABLE;
    }

    public void markIssued() {
        this.status = BookStatus.ISSUED;
    }

    public void markAvailable() {
        this.status = BookStatus.AVAILABLE;
    }

    @Override
    public String toString() {
        return String.format("Book[id=%s, title='%s', author='%s', isbn=%s, status=%s]",
                bookId, title, author, isbn, status);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return bookId.equals(book.bookId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookId);
    }
}
