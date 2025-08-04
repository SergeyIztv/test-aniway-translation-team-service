package com.example.testaniwaytranslationteamservice.exception.team;

public class UserIsNotAnOwnerOfTeamException extends RuntimeException {
    public UserIsNotAnOwnerOfTeamException(String message) {
        super("User is not an owner of team. " + message);
    }
}
