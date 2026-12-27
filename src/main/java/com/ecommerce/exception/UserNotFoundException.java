package com.ecommerce.exception;

public class UserNotFoundException extends ResourceNotFoundException{

	public UserNotFoundException(Long id) {
        super("An account with id " + id + " is not exist");
    }
	
}
