package com.dasther.calendariotributario.exception.department;

import com.dasther.calendariotributario.exception.ApplicationException;

public class DepartmentNotFoundException extends ApplicationException{

    public DepartmentNotFoundException() {
        super(DepartmentErrorCode.DEPARTMENT_NOT_FOUND);
    }
}