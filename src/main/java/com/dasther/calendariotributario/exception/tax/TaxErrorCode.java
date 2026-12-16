package com.dasther.calendariotributario.exception.tax;

import org.springframework.http.HttpStatus;

import com.dasther.calendariotributario.exception.ErrorCode;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TaxErrorCode implements ErrorCode{

    TAX_NOT_FOUND(
        HttpStatus.NOT_FOUND,
        "No existe el impuesto solicitado"
    );

    private final HttpStatus status;
    private final String message;

    @Override
    public String getCode() {
        return name();
    }
}
