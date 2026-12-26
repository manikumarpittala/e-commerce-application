package com.ecommerce.exception;

public class UserStatusAlreadySetException extends DuplicateResourceException{

    public UserStatusAlreadySetException(String message) {
        super(message);
    }
}
