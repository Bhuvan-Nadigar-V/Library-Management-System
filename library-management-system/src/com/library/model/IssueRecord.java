package com.library.model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Represents a single issue transaction of a Book to a Member.
 * returnDate is null while the book is still issued.
 */
public class IssueRecord {

    private final String recordId;
    private final String bookId;
    private final String memberId;
    private final LocalDateTime issueDate;
    private LocalDateTime returnDate;

    public IssueRecord(String recordId, String bookId, String memberId, LocalDateTime issueDate) {
        this.recordId = Objects.requireNonNull(recordId);
        this.bookId = Objects.requireNonNull(bookId);
        this.memberId = Objects.requireNonNull(memberId);
        this.issueDate = Objects.requireNonNull(issueDate);
    }

    public String getRecordId() {
        return recordId;
    }

    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDateTime getIssueDate() {
        return issueDate;
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void markReturned(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }

    @Override
    public String toString() {
        return String.format("IssueRecord[id=%s, bookId=%s, memberId=%s, issueDate=%s, returnDate=%s]",
                recordId, bookId, memberId, issueDate, returnDate == null ? "-" : returnDate);
    }
}
