package com.dasther.calendariotributario.exception.divipola;

import com.dasther.calendariotributario.exception.ApplicationException;

public class DivipolaConnectionException extends ApplicationException {

    public DivipolaConnectionException(Throwable cause) {
        super(DivipolaErrorCode.DIVIPOLA_CONNECTION_ERROR, cause);
    }
}