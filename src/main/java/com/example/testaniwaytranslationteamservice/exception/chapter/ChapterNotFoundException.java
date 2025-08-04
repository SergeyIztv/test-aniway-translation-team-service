package com.example.testaniwaytranslationteamservice.exception.chapter;

public class ChapterNotFoundException extends RuntimeException {
    public ChapterNotFoundException(String message) {
        super("Chapter not found. " + message);
    }
}
