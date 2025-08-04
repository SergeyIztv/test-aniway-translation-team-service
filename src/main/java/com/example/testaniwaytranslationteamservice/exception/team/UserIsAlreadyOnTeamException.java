package com.example.testaniwaytranslationteamservice.exception.team;

public class UserIsAlreadyOnTeamException extends RuntimeException {
    public UserIsAlreadyOnTeamException(String message) {
        super("User is already on team. " + message);
    }
}
