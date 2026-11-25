package com.example.postgres.dto;

public record MemberResponseDto(
        Long id,
        String firstName,
        String lastName,
        String middleName){
}
