package com.example.postgres.repository;

import com.example.postgres.entity.QrCode;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode, Long> {

    @EntityGraph(attributePaths = "member")
    Optional<QrCode> findByUuid(UUID uuid);

    boolean existsByMemberId(Long memberId);

    boolean existsByMember_IdAndActive(Long memberId, boolean active);
}
