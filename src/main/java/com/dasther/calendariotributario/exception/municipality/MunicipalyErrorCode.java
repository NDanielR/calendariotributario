package com.dasther.calendariotributario.exception.municipality;

import org.springframework.http.HttpStatus;

import com.dasther.calendariotributario.exception.ErrorCode;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MunicipalyErrorCode implements ErrorCode {
    
    MUNICIPALITY_INVALID_CODE(
        HttpStatus.BAD_REQUEST,
        "El código DANE del municipio debe contener 5 dígitos"
    ),

    MUNICIPALITY_NOT_FOUND(
        HttpStatus.NOT_FOUND,
        "No existe el municipio solicitado"
    );

    private final HttpStatus status;
    private final String message;

    @Override
    public String getCode() {
        return name();
    }
}
