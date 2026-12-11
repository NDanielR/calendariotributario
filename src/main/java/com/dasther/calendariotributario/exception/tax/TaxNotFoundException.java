package com.dasther.calendariotributario.exception.tax;

public class TaxNotFoundException extends RuntimeException{

    public TaxNotFoundException(){
        super("Uno o mas impuestos no existen.");
    }
    
}
