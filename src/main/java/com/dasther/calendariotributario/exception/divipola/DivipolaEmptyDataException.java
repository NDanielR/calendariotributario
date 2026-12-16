package com.dasther.calendariotributario.exception.divipola;

import com.dasther.calendariotributario.exception.ApplicationException;

public class DivipolaEmptyDataException extends ApplicationException {

    public DivipolaEmptyDataException() {
        super(DivipolaErrorCode.DIVIPOLA_EMPTY_DATA);
    }
}