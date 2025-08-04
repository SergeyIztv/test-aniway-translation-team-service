package com.example.testaniwaytranslationteamservice.exception.user;

public class UserAlreadyOwnsTeamException extends RuntimeException {
    public UserAlreadyOwnsTeamException(String message) {
        super("User already owns team. " + message);
    }
}
