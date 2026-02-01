package io.security.infra.repository.impl;

import io.security.domain.model.Member;
import io.security.domain.repository.MemberRepository;
import io.security.infra.entity.MemberEntity;
import io.security.infra.repository.MemberJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MemberRepositoryImpl implements MemberRepository {

    private final MemberJpaRepository memberJpaRepository;

    @Override
    public Member findById(Long memberId) {
        return memberJpaRepository.findById(memberId)
                .map(MemberEntity::toMember)
                .orElse(null);
    }

    @Override
    public Optional<Member> findByEmail(String email) {
        return memberJpaRepository.findByEmail(email)
                .map(MemberEntity::toMember);
    }

    @Override
    public Long save(Member member) {
        return memberJpaRepository.save(MemberEntity.from(member)).getId();
    }
}
