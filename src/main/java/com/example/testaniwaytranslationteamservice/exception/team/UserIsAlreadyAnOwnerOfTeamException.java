package com.example.testaniwaytranslationteamservice.exception.team;

public class UserIsAlreadyAnOwnerOfTeamException extends RuntimeException {
    public UserIsAlreadyAnOwnerOfTeamException(String message) {
        super("User is already owner of team. " + message);
    }
}
