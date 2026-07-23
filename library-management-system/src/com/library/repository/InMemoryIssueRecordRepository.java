package com.library.repository;

import com.library.model.IssueRecord;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InMemoryIssueRecordRepository implements IssueRecordRepository {

    private final Map<String, IssueRecord> storage = new ConcurrentHashMap<>();

    @Override
    public void save(IssueRecord record) {
        storage.put(record.getRecordId(), record);
    }

    @Override
    public Optional<IssueRecord> findActiveByBookId(String bookId) {
        return storage.values().stream()
                .filter(r -> r.getBookId().equals(bookId) && !r.isReturned())
                .findFirst();
    }

    @Override
    public List<IssueRecord> findAll() {
        return List.copyOf(storage.values());
    }

    @Override
    public List<IssueRecord> findByMemberId(String memberId) {
        return storage.values().stream()
                .filter(r -> r.getMemberId().equals(memberId))
                .collect(Collectors.toList());
    }
}
