package com.aws.people.infrastructure.out.jpa.exception;

public class PersonAlreadyExistsException extends RuntimeException {

    public PersonAlreadyExistsException(String message, Exception ex) {
        super(message, ex);
    }
}