package com.dasther.calendariotributario.exception.department;

import com.dasther.calendariotributario.exception.ApplicationException;

public class DepartmentInvalidCodeException extends ApplicationException {

    public DepartmentInvalidCodeException() {
        super(DepartmentErrorCode.DEPARTMENT_INVALID_CODE);
    }
}