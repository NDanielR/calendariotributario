package com.dasther.calendariotributario.exception.company;

import com.dasther.calendariotributario.exception.ApplicationException;

public class CompanyNotFoundException extends ApplicationException{

    public CompanyNotFoundException(){
        super(CompanyErrorCode.COMPANY_NOT_FOUND);
    }
}
