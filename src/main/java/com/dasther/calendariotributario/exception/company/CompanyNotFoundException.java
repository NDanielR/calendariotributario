package com.dasther.calendariotributario.exception.company;

public class CompanyNotFoundException extends RuntimeException{

    public CompanyNotFoundException(){

        super("No existe una empresa con ese NIT.");
    }
}
