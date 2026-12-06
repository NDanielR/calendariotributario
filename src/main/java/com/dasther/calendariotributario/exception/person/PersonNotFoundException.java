package com.dasther.calendariotributario.exception.person;

public class PersonNotFoundException extends RuntimeException{

    public PersonNotFoundException() {
        super("No existe una persona con esa cédula");
    }
    
}
