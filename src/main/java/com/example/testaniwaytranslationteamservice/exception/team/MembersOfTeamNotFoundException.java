package com.example.testaniwaytranslationteamservice.exception.team;

public class MembersOfTeamNotFoundException extends RuntimeException {
    public MembersOfTeamNotFoundException(String message) {
        super("Members of team not found. " + message);
    }
}
