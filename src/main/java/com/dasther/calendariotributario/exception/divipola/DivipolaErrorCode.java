package com.dasther.calendariotributario.exception.divipola;

import org.springframework.http.HttpStatus;

import com.dasther.calendariotributario.exception.ErrorCode;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum DivipolaErrorCode implements ErrorCode{
    
    DIVIPOLA_CONNECTION_ERROR(
        HttpStatus.BAD_GATEWAY,
        "No fue posible consultar la API DIVIPOLA"
    ),

    DIVIPOLA_EMPTY_DATA(
        HttpStatus.BAD_GATEWAY,
        "La fuente DIVIPOLA no proporcionó registros"
    ),

    DIVIPOLA_INVALID_DATA(
        HttpStatus.BAD_GATEWAY,
        "La fuente DIVIPOLA proporcionó información inválida"
    ),

    DIVIPOLA_SYNCHRONIZATION_ERROR(
        HttpStatus.INTERNAL_SERVER_ERROR,
        "No fue posible sincronizar el catálogo DIVIPOLA"
    );

    private final HttpStatus status;
    private final String message;

    @Override
    public String getCode() {
        return name();
    }
}
