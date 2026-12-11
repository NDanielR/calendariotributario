package com.dasther.calendariotributario.exception.city;

public class CityNotFoundException extends RuntimeException{

    public CityNotFoundException() {
    super("Una o más ciudades no existen.");
}
    
}
