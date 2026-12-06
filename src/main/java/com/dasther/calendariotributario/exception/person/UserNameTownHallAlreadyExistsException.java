package com.dasther.calendariotributario.exception.person;

public class UserNameTownHallAlreadyExistsException extends RuntimeException {

    public UserNameTownHallAlreadyExistsException() {
        super("El usuario de la alcaldía ya está registrado.");
    }
}
