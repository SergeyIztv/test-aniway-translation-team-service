package com.example.testaniwaytranslationteamservice.exception;

public class InvalidRequestException extends RuntimeException {
    public InvalidRequestException(String message) {
        super("Invalid request. " + message);
    }
}
