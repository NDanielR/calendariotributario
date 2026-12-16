package com.dasther.calendariotributario.exception.municipality;

import com.dasther.calendariotributario.exception.ApplicationException;

public class MunicipalityInvalidCodeException extends ApplicationException {

    public MunicipalityInvalidCodeException() {
        super(MunicipalyErrorCode.MUNICIPALITY_INVALID_CODE);
    }
}