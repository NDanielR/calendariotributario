package com.dasther.calendariotributario.exception;

import lombok.Getter;

@Getter
public class ApplicationException extends RuntimeException{
    
    private final ErrorCode errorCode;

    protected ApplicationException(ErrorCode errorCode) {

        super(errorCode.getMessage());

        this.errorCode = errorCode;
    }

    protected ApplicationException(ErrorCode errorCode, Throwable cause) {

        super(errorCode.getMessage(), cause);

        this.errorCode = errorCode;
    }

    protected ApplicationException(ErrorCode errorCode, String message) {

        super(message);

        this.errorCode = errorCode;
    }
}
