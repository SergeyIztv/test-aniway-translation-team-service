package com.example.testaniwaytranslationteamservice.exception.title;

public class TitleNotFoundException extends RuntimeException {
    public TitleNotFoundException(String message) {
        super("Title not found. " + message);
    }
}
