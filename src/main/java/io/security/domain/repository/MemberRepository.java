package io.security.domain.repository;

import io.security.domain.model.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {

    Member findById(Long memberId);
    Optional<Member> findByEmail(String email);
    Long save(Member member);

}
