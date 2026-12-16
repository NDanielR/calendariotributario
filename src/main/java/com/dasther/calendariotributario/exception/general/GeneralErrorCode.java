package com.dasther.calendariotributario.exception.general;

import org.springframework.http.HttpStatus;
import com.dasther.calendariotributario.exception.ErrorCode;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum GeneralErrorCode implements ErrorCode {

    VALIDATION_ERROR(
        HttpStatus.BAD_REQUEST,
        "Revisa los campos de la solicitud"
    ),

    INTERNAL_ERROR(
        HttpStatus.INTERNAL_SERVER_ERROR,
        "Ocurrió un error inesperado. Intenta nuevamente."
    );

    private final HttpStatus status;
    private final String message;

    @Override
    public String getCode() {
        return name();
    }
}