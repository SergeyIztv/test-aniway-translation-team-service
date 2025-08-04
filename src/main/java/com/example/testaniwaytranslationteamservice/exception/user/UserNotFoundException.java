package com.example.testaniwaytranslationteamservice.exception.user;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message) {
        super("User not found. " + message);
    }
}
