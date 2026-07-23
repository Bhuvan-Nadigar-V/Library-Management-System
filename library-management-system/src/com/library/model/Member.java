package com.library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Represents a registered library member.
 * Tracks the ids of books currently issued to this member.
 */
public class Member {

    private final String memberId;
    private final String name;
    private final String email;
    private final List<String> issuedBookIds = new ArrayList<>();

    public Member(String memberId, String name, String email) {
        this.memberId = Objects.requireNonNull(memberId, "memberId cannot be null");
        this.name = Objects.requireNonNull(name, "name cannot be null");
        this.email = Objects.requireNonNull(email, "email cannot be null");
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getIssuedBookIds() {
        return Collections.unmodifiableList(issuedBookIds);
    }

    public void addIssuedBook(String bookId) {
        issuedBookIds.add(bookId);
    }

    public void removeIssuedBook(String bookId) {
        issuedBookIds.remove(bookId);
    }

    public boolean hasIssuedBook(String bookId) {
        return issuedBookIds.contains(bookId);
    }

    @Override
    public String toString() {
        return String.format("Member[id=%s, name='%s', email=%s, issuedBooks=%s]",
                memberId, name, email, issuedBookIds);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member)) return false;
        Member member = (Member) o;
        return memberId.equals(member.memberId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(memberId);
    }
}
