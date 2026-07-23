package com.library;

import com.library.repository.BookRepository;
import com.library.repository.InMemoryBookRepository;
import com.library.repository.InMemoryIssueRecordRepository;
import com.library.repository.InMemoryMemberRepository;
import com.library.repository.IssueRecordRepository;
import com.library.repository.MemberRepository;
import com.library.service.CatalogService;
import com.library.service.IssueService;
import com.library.service.LibraryCatalogService;
import com.library.service.LibraryIssueService;
import com.library.service.MemberManagementService;
import com.library.service.MemberService;

/**
 * Facade that wires up repositories and services and exposes a single,
 * simple entry point to the rest of the system (Facade pattern).
 * Callers (e.g. Main, a REST controller, a CLI) only need to talk to
 * this class instead of instantiating and wiring every component.
 */
public class Library {

    private final CatalogService catalogService;
    private final MemberService memberService;
    private final IssueService issueService;

    public Library() {
        BookRepository bookRepository = new InMemoryBookRepository();
        MemberRepository memberRepository = new InMemoryMemberRepository();
        IssueRecordRepository issueRecordRepository = new InMemoryIssueRecordRepository();

        this.catalogService = new LibraryCatalogService(bookRepository);
        this.memberService = new MemberManagementService(memberRepository);
        this.issueService = new LibraryIssueService(bookRepository, memberRepository, issueRecordRepository);
    }

    /**
     * Constructor allowing custom implementations to be injected
     * (useful for tests or swapping in persistent storage later).
     */
    public Library(CatalogService catalogService, MemberService memberService, IssueService issueService) {
        this.catalogService = catalogService;
        this.memberService = memberService;
        this.issueService = issueService;
    }

    public CatalogService catalog() {
        return catalogService;
    }

    public MemberService members() {
        return memberService;
    }

    public IssueService issueDesk() {
        return issueService;
    }
}
