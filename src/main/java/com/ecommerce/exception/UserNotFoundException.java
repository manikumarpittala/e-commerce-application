package com.ecommerce.exception;

public class UserNotFoundException extends RuntimeException{

	public UserNotFoundException(Long id) {
        super("An account with id " + id + " is not exist");
    }
	
}
