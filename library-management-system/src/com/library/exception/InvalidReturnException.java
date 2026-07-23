package com.library.exception;

/**
 * Thrown when a return is attempted for a book that was not issued,
 * or not issued to the given member.
 */
public class InvalidReturnException extends RuntimeException {
    public InvalidReturnException(String message) {
        super(message);
    }
}
