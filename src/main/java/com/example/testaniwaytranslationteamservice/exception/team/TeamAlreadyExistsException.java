package com.example.testaniwaytranslationteamservice.exception.team;

public class TeamAlreadyExistsException extends RuntimeException {
    public TeamAlreadyExistsException(String message) {
        super("Team already exists. " + message);
    }
}
