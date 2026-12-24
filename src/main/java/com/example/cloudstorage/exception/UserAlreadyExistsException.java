package com.example.cloudstorage.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class UserAlreadyExistsException extends ApiException {

    public UserAlreadyExistsException(String username) {
        super("Username already taken: " + username, HttpStatus.CONFLICT);
    }
}
