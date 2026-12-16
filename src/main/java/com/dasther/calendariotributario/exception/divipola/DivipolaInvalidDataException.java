package com.dasther.calendariotributario.exception.divipola;

import com.dasther.calendariotributario.exception.ApplicationException;

public class DivipolaInvalidDataException extends ApplicationException {

    public DivipolaInvalidDataException() {
        super(DivipolaErrorCode.DIVIPOLA_INVALID_DATA);
    }

    public DivipolaInvalidDataException(String message) {
        super(DivipolaErrorCode.DIVIPOLA_INVALID_DATA, message);
    }

    public DivipolaInvalidDataException(Throwable cause) {
        super(DivipolaErrorCode.DIVIPOLA_INVALID_DATA, cause);
    }
}