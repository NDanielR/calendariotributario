package com.dasther.calendariotributario.exception.company;

import org.springframework.http.HttpStatus;

import com.dasther.calendariotributario.exception.ErrorCode;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum CompanyErrorCode implements ErrorCode  {
    
    COMPANY_ALREADY_EXISTS(HttpStatus.CONFLICT,
        "Ya existe una empresa registrada con este NIT"
    ),

    COMPANY_NOT_FOUND(HttpStatus.NOT_FOUND,
        "No existe la empresa solicitada"
    );

    private final HttpStatus status;
    
    private final String message;

    @Override
    public String getCode() {
        return name();
    }
}
