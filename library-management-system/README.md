# Library Management System — Low-Level Design (LLD)

## Project Overview
A console-based Library Management System built in Java to demonstrate
proper Low-Level Design: clear separation of responsibilities, programming
to interfaces, and adherence to SOLID principles. The system supports
adding books, registering members, issuing books, returning books, and
preventing a book from being issued if it is already checked out.

## Problem Statement
Design and implement a Library Management System that models real-world
library operations:
- Add and manage books in the library
- Register and manage members
- Issue a book to a member
- Return a book
- Track whether a book is available or issued
- Prevent issuing unavailable (already-issued) books

## High-Level Design

The system is split into three layers:

```
Model        -> plain data holders + core invariants (Book, Member, IssueRecord, BookStatus)
Repository   -> storage abstraction (interfaces) + in-memory implementations
Service      -> business logic (Catalog, Member, Issue/Return workflows)
Library      -> Facade that wires everything together for callers
```

Services depend only on repository **interfaces**, never on concrete
storage classes. This means the in-memory repositories used here can be
swapped for JDBC / file / NoSQL-backed repositories later with zero
changes to any service class — a direct application of the **Dependency
Inversion Principle**.

### SOLID principles applied
- **Single Responsibility** — `CatalogService` only manages books,
  `MemberService` only manages members, `IssueService` only handles the
  issue/return workflow and its business rules. Each has exactly one
  reason to change.
- **Open/Closed** — new repository implementations (e.g. a database-backed
  one) can be added by implementing `BookRepository` / `MemberRepository` /
  `IssueRecordRepository` without modifying existing service code.
- **Liskov Substitution** — any implementation of a repository interface
  can be substituted for another without breaking service behavior.
- **Interface Segregation** — repository and service interfaces are kept
  narrow and focused on one concern each, rather than one large interface.
- **Dependency Inversion** — services depend on abstractions
  (`BookRepository`, `MemberRepository`, `IssueRecordRepository`), and the
  `Library` facade is the only place concrete implementations are chosen.

### Design patterns used
- **Facade** — `Library` gives callers a single, simple entry point
  (`catalog()`, `members()`, `issueDesk()`) instead of requiring them to
  wire up repositories and services themselves.
- **Repository** — persistence is abstracted behind interfaces so business
  logic never talks to storage details directly.

## Key Classes and Responsibilities

| Class | Responsibility |
|---|---|
| `model.Book` | Holds book data (id, title, author, isbn) and its `BookStatus`; exposes `markIssued()` / `markAvailable()`. |
| `model.Member` | Holds member data and the list of book ids currently issued to them. |
| `model.IssueRecord` | Represents one issue transaction (book, member, issue date, return date). |
| `model.BookStatus` | Enum: `AVAILABLE`, `ISSUED`. |
| `repository.BookRepository` / `MemberRepository` / `IssueRecordRepository` | Storage abstractions. |
| `repository.InMemory*Repository` | In-memory implementations backed by a `Map`. |
| `service.CatalogService` / `LibraryCatalogService` | Add books, fetch a book, list all/available books. |
| `service.MemberService` / `MemberManagementService` | Register members, fetch a member, list members. |
| `service.IssueService` / `LibraryIssueService` | Issue a book (rejects if already issued), return a book, and expose issue history. This is where the core business rule — **a book cannot be issued unless `AVAILABLE`** — is enforced. |
| `Library` | Facade wiring repositories + services together; single entry point for callers. |
| `Main` | Demonstrates the full workflow end to end. |
| `exception.*` | `BookNotFoundException`, `MemberNotFoundException`, `BookNotAvailableException`, `InvalidReturnException`, `DuplicateEntityException` — specific, descriptive runtime exceptions instead of generic ones. |

## Project Structure
```
library-management-system/
├── README.md
├── .gitignore
└── src/
    └── com/
        └── library/
            ├── Main.java
            ├── Library.java
            ├── model/
            │   ├── Book.java
            │   ├── Member.java
            │   ├── IssueRecord.java
            │   └── BookStatus.java
            ├── repository/
            │   ├── BookRepository.java
            │   ├── MemberRepository.java
            │   ├── IssueRecordRepository.java
            │   ├── InMemoryBookRepository.java
            │   ├── InMemoryMemberRepository.java
            │   └── InMemoryIssueRecordRepository.java
            ├── service/
            │   ├── CatalogService.java
            │   ├── LibraryCatalogService.java
            │   ├── MemberService.java
            │   ├── MemberManagementService.java
            │   ├── IssueService.java
            │   └── LibraryIssueService.java
            └── exception/
                ├── BookNotFoundException.java
                ├── MemberNotFoundException.java
                ├── BookNotAvailableException.java
                ├── InvalidReturnException.java
                └── DuplicateEntityException.java
```

## Instructions to Run

Requires a JDK (Java 11+; developed and tested on Java 21). No external
dependencies or build tool required.

**Compile:**
```bash
javac -d out $(find src -name "*.java")
```

**Run:**
```bash
java -cp out com.library.Main
```

`Main` runs a full demo: adds books, registers members, issues a book,
attempts (and correctly rejects) issuing that same book to a second
member, returns the book, then successfully issues it to the second
member, and finally prints the full issue history.

## Possible Extensions
- Persist data with a real database (implement the repository interfaces
  against JDBC or JPA — no service code changes needed).
- Add due dates and fine calculation for overdue returns.
- Add a `SearchService` for searching books by title/author/genre.
- Wrap the `Library` facade behind a REST API.
