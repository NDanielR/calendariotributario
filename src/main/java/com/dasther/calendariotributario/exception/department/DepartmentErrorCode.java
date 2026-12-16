package com.dasther.calendariotributario.exception.department;

import org.springframework.http.HttpStatus;

import com.dasther.calendariotributario.exception.ErrorCode;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum DepartmentErrorCode implements ErrorCode {
    
    DEPARTMENT_INVALID_CODE(
        HttpStatus.BAD_REQUEST,
        "El código DANE del departamento debe contener 2 dígitos"
    ),

    DEPARTMENT_NOT_FOUND(
        HttpStatus.NOT_FOUND,
        "No existe el departamento solicitado"
    );

    private final HttpStatus status;
    private final String message;

    @Override
    public String getCode() {
        return name();
    }
}
