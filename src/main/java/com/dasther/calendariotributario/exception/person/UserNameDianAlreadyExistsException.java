package com.dasther.calendariotributario.exception.person;

public class UserNameDianAlreadyExistsException extends RuntimeException {

    public UserNameDianAlreadyExistsException() {
        super("El usuario DIAN ya está registrado.");
    }
}
