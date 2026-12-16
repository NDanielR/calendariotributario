package com.dasther.calendariotributario.exception.tax;

import com.dasther.calendariotributario.exception.ApplicationException;

public class TaxNotFoundException extends ApplicationException{

    public TaxNotFoundException(){
        super(TaxErrorCode.TAX_NOT_FOUND);
    }
}
