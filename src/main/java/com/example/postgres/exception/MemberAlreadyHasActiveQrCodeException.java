package com.example.postgres.exception;

public class MemberAlreadyHasActiveQrCodeException extends RuntimeException {
    public MemberAlreadyHasActiveQrCodeException(String message) {
        super(message);
    }
}
