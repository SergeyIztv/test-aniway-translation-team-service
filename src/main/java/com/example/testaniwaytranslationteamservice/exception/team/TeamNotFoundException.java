package com.example.testaniwaytranslationteamservice.exception.team;

public class TeamNotFoundException extends RuntimeException {
    public TeamNotFoundException(String message) {
        super("Team not found. " + message);
    }
}
