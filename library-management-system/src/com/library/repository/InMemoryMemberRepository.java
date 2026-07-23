package com.library.repository;

import com.library.model.Member;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryMemberRepository implements MemberRepository {

    private final Map<String, Member> storage = new ConcurrentHashMap<>();

    @Override
    public void save(Member member) {
        storage.put(member.getMemberId(), member);
    }

    @Override
    public Optional<Member> findById(String memberId) {
        return Optional.ofNullable(storage.get(memberId));
    }

    @Override
    public List<Member> findAll() {
        return List.copyOf(storage.values());
    }

    @Override
    public boolean existsById(String memberId) {
        return storage.containsKey(memberId);
    }
}
