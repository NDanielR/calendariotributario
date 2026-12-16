package com.dasther.calendariotributario.exception.person;

import com.dasther.calendariotributario.exception.ApplicationException;

public class PersonNotFoundException extends ApplicationException{

    public PersonNotFoundException() {
        super(PersonErrorCode.PERSON_NOT_FOUND);
    }
    
}
