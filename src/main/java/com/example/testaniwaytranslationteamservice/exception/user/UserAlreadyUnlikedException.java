package com.example.testaniwaytranslationteamservice.exception.user;

public class UserAlreadyUnlikedException extends RuntimeException {
    public UserAlreadyUnlikedException(String message) {
        super("User already unliked. " + message);
    }
}
