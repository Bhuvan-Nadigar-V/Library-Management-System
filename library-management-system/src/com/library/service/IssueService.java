package com.library.service;

import com.library.model.IssueRecord;

import java.util.List;

/**
 * Responsible only for the issue/return workflow and its business rules
 * (e.g. preventing issuing an already-issued book). Kept separate from
 * CatalogService and MemberService so each class has one reason to change.
 */
public interface IssueService {

    IssueRecord issueBook(String bookId, String memberId);

    IssueRecord returnBook(String bookId, String memberId);

    List<IssueRecord> getIssueHistory();

    List<IssueRecord> getIssueHistoryForMember(String memberId);
}
