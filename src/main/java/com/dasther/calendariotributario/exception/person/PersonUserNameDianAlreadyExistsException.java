package com.dasther.calendariotributario.exception.person;

import com.dasther.calendariotributario.exception.ApplicationException;

public class PersonUserNameDianAlreadyExistsException extends ApplicationException {

    public PersonUserNameDianAlreadyExistsException() {
        super(PersonErrorCode.PERSON_USERNAME_DIAN_ALREADY_EXISTS);
    }
}
