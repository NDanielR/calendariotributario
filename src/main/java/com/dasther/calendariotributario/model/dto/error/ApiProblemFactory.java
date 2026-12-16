package com.dasther.calendariotributario.model.dto.error;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

import com.dasther.calendariotributario.exception.ErrorCode;

public final class ApiProblemFactory {

    private ApiProblemFactory() {
    }

    public static ProblemDetail create(
            HttpStatus status,
            String detail,
            String code) {

        var problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setTitle(status.getReasonPhrase());
        problem.setProperty("code", code);
        problem.setProperty("timestamp", Instant.now());

        return problem;
    }

    public static ProblemDetail create(ErrorCode error){

        return create(
            error.getStatus(),
            error.getMessage(),
            error.getCode());
    }  
}
