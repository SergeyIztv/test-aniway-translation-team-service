package com.example.testaniwaytranslationteamservice.exception.user;

public class UserAlreadyLikedException extends RuntimeException {
    public UserAlreadyLikedException(String message) {
        super("User already liked. " + message);
    }
}
