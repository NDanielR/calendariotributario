package com.dasther.calendariotributario.exception.municipality;

import com.dasther.calendariotributario.exception.ApplicationException;

public class MunicipalityNotFoundException extends ApplicationException {

    public MunicipalityNotFoundException() {
        super(MunicipalyErrorCode.MUNICIPALITY_NOT_FOUND);
    }
}