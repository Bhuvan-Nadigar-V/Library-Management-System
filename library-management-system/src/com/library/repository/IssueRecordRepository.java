package com.library.repository;

import com.library.model.IssueRecord;

import java.util.List;
import java.util.Optional;

public interface IssueRecordRepository {

    void save(IssueRecord record);

    /**
     * Returns the currently active (not yet returned) issue record for a book, if any.
     */
    Optional<IssueRecord> findActiveByBookId(String bookId);

    List<IssueRecord> findAll();

    List<IssueRecord> findByMemberId(String memberId);
}
