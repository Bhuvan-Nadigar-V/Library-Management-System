package com.library.exception;

/**
 * Thrown when an attempt is made to issue a book that is already issued.
 */
public class BookNotAvailableException extends RuntimeException {
    public BookNotAvailableException(String bookId) {
        super("Book with id " + bookId + " is currently not available (already issued)");
    }
}
