package com.example.postgres.repository;

import com.example.postgres.entity.Member;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    @EntityGraph(attributePaths = "qrCodes")
    Optional<Member> findWithQrCodesById(Long id);
}
