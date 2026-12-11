package com.dasther.calendariotributario.exception.company;

public class CompanyAlreadyExistsException extends RuntimeException{

    public CompanyAlreadyExistsException(){

        super("Ya existe una empresa con este NIT.");
    }
    
}
