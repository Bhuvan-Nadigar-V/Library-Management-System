package com.library.exception;

/**
 * Thrown when trying to add a Book or Member whose id already exists.
 */
public class DuplicateEntityException extends RuntimeException {
    public DuplicateEntityException(String message) {
        super(message);
    }
}
