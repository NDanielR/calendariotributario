package com.dasther.calendariotributario.exception.divipola;

import com.dasther.calendariotributario.exception.ApplicationException;

public class DivipolaSynchronizationException extends ApplicationException {

    public DivipolaSynchronizationException(Throwable cause) {
        super(DivipolaErrorCode.DIVIPOLA_SYNCHRONIZATION_ERROR, cause);
    }
}