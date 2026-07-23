package com.library.service;

import com.library.exception.BookNotAvailableException;
import com.library.exception.BookNotFoundException;
import com.library.exception.InvalidReturnException;
import com.library.exception.MemberNotFoundException;
import com.library.model.Book;
import com.library.model.IssueRecord;
import com.library.model.Member;
import com.library.repository.BookRepository;
import com.library.repository.IssueRecordRepository;
import com.library.repository.MemberRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Core business logic for issuing and returning books.
 *
 * This class coordinates between BookRepository, MemberRepository and
 * IssueRecordRepository, but does not know or care how any of them are
 * implemented (Dependency Inversion Principle). It enforces the core
 * invariant of the system: a book cannot be issued unless it is AVAILABLE.
 */
public class LibraryIssueService implements IssueService {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final IssueRecordRepository issueRecordRepository;

    public LibraryIssueService(BookRepository bookRepository,
                                MemberRepository memberRepository,
                                IssueRecordRepository issueRecordRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.issueRecordRepository = issueRecordRepository;
    }

    @Override
    public IssueRecord issueBook(String bookId, String memberId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new MemberNotFoundException(memberId));

        if (!book.isAvailable()) {
            throw new BookNotAvailableException(bookId);
        }

        book.markIssued();
        bookRepository.save(book);

        member.addIssuedBook(bookId);
        memberRepository.save(member);

        IssueRecord record = new IssueRecord(
                UUID.randomUUID().toString(),
                bookId,
                memberId,
                LocalDateTime.now()
        );
        issueRecordRepository.save(record);
        return record;
    }

    @Override
    public IssueRecord returnBook(String bookId, String memberId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new MemberNotFoundException(memberId));

        if (!member.hasIssuedBook(bookId)) {
            throw new InvalidReturnException(
                    "Book " + bookId + " was not issued to member " + memberId);
        }

        Optional<IssueRecord> activeRecord = issueRecordRepository.findActiveByBookId(bookId);
        if (activeRecord.isEmpty()) {
            throw new InvalidReturnException(
                    "No active issue record found for book " + bookId);
        }

        IssueRecord record = activeRecord.get();
        record.markReturned(LocalDateTime.now());
        issueRecordRepository.save(record);

        book.markAvailable();
        bookRepository.save(book);

        member.removeIssuedBook(bookId);
        memberRepository.save(member);

        return record;
    }

    @Override
    public List<IssueRecord> getIssueHistory() {
        return issueRecordRepository.findAll();
    }

    @Override
    public List<IssueRecord> getIssueHistoryForMember(String memberId) {
        return issueRecordRepository.findByMemberId(memberId);
    }
}
