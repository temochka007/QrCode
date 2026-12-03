package com.example.postgres.controller;

import com.example.postgres.exception.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(QrCodeAlreadyUsedException.class)
    public ResponseEntity<String> handleQrCodeAlreadyUsed(QrCodeAlreadyUsedException exception){
        String body = new String(exception.getMessage());
        return ResponseEntity.status(409).body(body);
    }

    @ExceptionHandler(QrCodeNotFoundException.class)
    public ResponseEntity<String> handleQrCodeNotFound(QrCodeNotFoundException exception){
        String body = new String(exception.getMessage());
        return ResponseEntity.status(404).body(body);
    }

    @ExceptionHandler(MemberHasQrCodesException.class)
    public ResponseEntity<String> handlerMemberHasQrCode (MemberHasQrCodesException exception){
        String body = new String((exception.getMessage()));
        return ResponseEntity.status(409).body(body);
    }

    @ExceptionHandler(MemberNotFoundException.class)
    public ResponseEntity<String> handlerMemberNotFound (MemberNotFoundException exception){
        String body = new String(exception.getMessage());
        return ResponseEntity.status(404).body(body);
    }

    @ExceptionHandler(QrCodeActiveDeletionException.class)
    public ResponseEntity<String> handlerQrCodeActiveDeletion (QrCodeActiveDeletionException exception){
        String body = new String(exception.getMessage());
        return ResponseEntity.status(409).body(body);
    }

    @ExceptionHandler(MemberAlreadyHasActiveQrCodeException.class)
    public ResponseEntity<String> handlerMemberHasActiveQrCode(MemberAlreadyHasActiveQrCodeException exception){
        String body = new String(exception.getMessage());
        return ResponseEntity.status(409).body(body);
    }

}
