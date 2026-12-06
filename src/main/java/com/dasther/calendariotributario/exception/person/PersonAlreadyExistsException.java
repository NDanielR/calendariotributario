package com.dasther.calendariotributario.exception.person;

public class PersonAlreadyExistsException extends RuntimeException{

    public PersonAlreadyExistsException(){
        super("Ya existe una persona con esta cedula");
    }
    
}
