package com.dasther.calendariotributario.exception.person;

import com.dasther.calendariotributario.exception.ApplicationException;

public class PersonUserNameTownHallAlreadyExistsException extends ApplicationException {

    public PersonUserNameTownHallAlreadyExistsException() {
        super(PersonErrorCode.PERSON_USERNAME_TOWN_HALL_ALREADY_EXISTS);
    }
}
