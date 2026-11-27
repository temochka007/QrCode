package com.example.postgres.exception;

public class QrCodeActiveDeletionException extends RuntimeException{
    public QrCodeActiveDeletionException(String message){
        super(message);
    }
}
