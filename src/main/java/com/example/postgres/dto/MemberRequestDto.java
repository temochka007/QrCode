package com.example.postgres.dto;

public record MemberRequestDto(
        String firstName,
        String lastName,
        String middleName) {
}
