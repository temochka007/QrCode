package com.example.postgres.exception;

public class MemberHasQrCodesException extends RuntimeException {
    public MemberHasQrCodesException(String message) {
        super(message);
    }
}
