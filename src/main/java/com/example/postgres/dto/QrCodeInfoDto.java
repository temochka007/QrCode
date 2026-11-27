package com.example.postgres.dto;

import java.util.UUID;

public record QrCodeInfoDto(
        Long id,
        UUID uuid,
        boolean active,
        Long memberId

) {
}
