package com.example.testaniwaytranslationteamservice.exception.team;

public class UserInTeamNotFoundException extends RuntimeException {
    public UserInTeamNotFoundException(String message) {
        super("User in team not found." + message);
    }
}
