package com.dasther.calendariotributario.exception.company;

import com.dasther.calendariotributario.exception.ApplicationException;

public class CompanyAlreadyExistsException extends ApplicationException{

    public CompanyAlreadyExistsException(){
        super(CompanyErrorCode.COMPANY_ALREADY_EXISTS);
    }
    
}
