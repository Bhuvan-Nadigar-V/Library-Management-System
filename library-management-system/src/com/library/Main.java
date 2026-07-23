package com.library;

import com.library.exception.BookNotAvailableException;
import com.library.model.Book;
import com.library.model.IssueRecord;
import com.library.model.Member;

/**
 * Demonstrates the Library Management System end to end:
 * adding books, registering members, issuing, returning,
 * and the prevention of issuing an already-issued book.
 */
public class Main {

    public static void main(String[] args) {
        Library library = new Library();

        System.out.println("=== Adding books to catalog ===");
        Book b1 = library.catalog().addBook("B1", "Clean Code", "Robert C. Martin", "9780132350884");
        Book b2 = library.catalog().addBook("B2", "Design Patterns", "Gang of Four", "9780201633610");
        Book b3 = library.catalog().addBook("B3", "The Pragmatic Programmer", "Andrew Hunt", "9780135957059");
        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);

        System.out.println("\n=== Registering members ===");
        Member m1 = library.members().registerMember("M1", "Asha Rao", "asha@example.com");
        Member m2 = library.members().registerMember("M2", "Ravi Kumar", "ravi@example.com");
        System.out.println(m1);
        System.out.println(m2);

        System.out.println("\n=== Issuing B1 to M1 ===");
        IssueRecord record1 = library.issueDesk().issueBook("B1", "M1");
        System.out.println("Issued: " + record1);
        System.out.println("Book status: " + library.catalog().getBook("B1").getStatus());

        System.out.println("\n=== Attempting to issue the same book (B1) to M2 ===");
        try {
            library.issueDesk().issueBook("B1", "M2");
        } catch (BookNotAvailableException e) {
            System.out.println("Expected failure: " + e.getMessage());
        }

        System.out.println("\n=== Available books right now ===");
        library.catalog().listAvailableBooks().forEach(System.out::println);

        System.out.println("\n=== Returning B1 from M1 ===");
        IssueRecord returned = library.issueDesk().returnBook("B1", "M1");
        System.out.println("Return recorded: " + returned);
        System.out.println("Book status: " + library.catalog().getBook("B1").getStatus());

        System.out.println("\n=== Now M2 can issue B1 ===");
        IssueRecord record2 = library.issueDesk().issueBook("B1", "M2");
        System.out.println("Issued: " + record2);

        System.out.println("\n=== Full issue history ===");
        library.issueDesk().getIssueHistory().forEach(System.out::println);

        System.out.println("\n=== All books in catalog ===");
        library.catalog().listAllBooks().forEach(System.out::println);
    }
}
