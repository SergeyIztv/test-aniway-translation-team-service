package com.example.testaniwaytranslationteamservice.exception.user;

public class InvalidUserRoleException extends RuntimeException {
    public InvalidUserRoleException(String message) {
        super("Invalid user role. " + message);
    }
}
