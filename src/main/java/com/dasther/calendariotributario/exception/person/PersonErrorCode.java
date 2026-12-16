package com.dasther.calendariotributario.exception.person;

import org.springframework.http.HttpStatus;

import com.dasther.calendariotributario.exception.ErrorCode;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PersonErrorCode implements ErrorCode {

    PERSON_ALREADY_EXISTS(
        HttpStatus.CONFLICT,
        "Ya existe una persona con esta cédula"
    ),

    PERSON_NOT_FOUND(
        HttpStatus.NOT_FOUND,
        "No existe una persona con esa cédula"
    ),

    PERSON_USERNAME_DIAN_ALREADY_EXISTS(
        HttpStatus.CONFLICT,
        "El nombre de usuario de la DIAN ya se encuentra registrado"
    ),

    PERSON_USERNAME_TOWN_HALL_ALREADY_EXISTS(
        HttpStatus.CONFLICT,
        "El nombre de usuario de la alcaldía ya se encuentra registrado"
    );

    private final HttpStatus status;
    private final String message;

    @Override
    public String getCode() {
        return name();
    }

    
}