package com.dasther.calendariotributario.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.dasther.calendariotributario.exception.ApplicationException;
import com.dasther.calendariotributario.exception.ErrorCode;

import com.dasther.calendariotributario.exception.general.GeneralErrorCode;
import com.dasther.calendariotributario.model.dto.error.ApiProblemFactory;
import com.dasther.calendariotributario.model.dto.error.FieldErrorDetail;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

 // TODO: Pendiente verificar almacenamiento de log
    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // Excepciones personalizadas de la aplicación

    @ExceptionHandler(ApplicationException.class)
    public ProblemDetail handleApplicationException(
            ApplicationException ex) {

        ErrorCode errorCode = ex.getErrorCode();

        if (errorCode.getStatus().is5xxServerError()) {

            log.error(
                    "Error de aplicación [{}]",
                    errorCode.getCode(),
                    ex);
        }

        return ApiProblemFactory.create(errorCode);
    }

    // Excepciones de validación de datos

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        var errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> new FieldErrorDetail(
                        error.getField(),
                        error.getDefaultMessage()))
                .toList();

        var problem = ApiProblemFactory.create(
                GeneralErrorCode.VALIDATION_ERROR);

        problem.setProperty("errors", errors);

        return handleExceptionInternal(
                ex, problem, headers, status, request);
    }

    // Excepciones inesperadas

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpectedException(Exception ex) {

        log.error(
                "Error inesperado al procesar la solicitud",
                ex);

        return ApiProblemFactory.create(
                GeneralErrorCode.INTERNAL_ERROR);
    }
}