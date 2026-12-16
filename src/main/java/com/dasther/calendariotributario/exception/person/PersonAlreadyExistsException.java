package com.dasther.calendariotributario.exception.person;

import com.dasther.calendariotributario.exception.ApplicationException;

public class PersonAlreadyExistsException extends ApplicationException{

    public PersonAlreadyExistsException(){
        super(PersonErrorCode.PERSON_ALREADY_EXISTS);
    }
    
}
