package com.example.postgres.dto;

import java.util.UUID;

public record QrCodeResponseDto(
        String firstName,
        String lastName,
        String middleName,
        UUID newQrCode){

}



